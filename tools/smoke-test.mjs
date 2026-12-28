// Checks a RUNNING currency backend. Usage: node tools/smoke-test.mjs [baseUrl]
const root = `${(process.argv[2] || 'http://127.0.0.1:8081').replace(/\/$/, '')}/api/currencies`;
let failed = 0;

async function call(method, path = '', body, headers = {}) {
    const response = await fetch(root + path, {
        method,
        headers: {Accept: 'application/json', 'Content-Type': 'application/json', ...headers},
        body: body === undefined ? undefined : JSON.stringify(body),
    });
    const text = await response.text();
    let json = null;
    try {
        json = JSON.parse(text);
    } catch { /* empty or not JSON */
    }
    return {status: response.status, headers: response.headers, json};
}

function check(name, ok, got) {
    if (!ok) failed += 1;
    console.log(`${ok ? 'pass' : 'FAIL'}  ${name}${ok ? '' : `  (got ${got})`}`);
}

const list = await call('GET');
check('list returns 200 and an array', list.status === 200 && Array.isArray(list.json), list.status);
const used = new Set((list.json || []).map((c) => c.code));
const [code, other] = ['ZZA', 'ZZB', 'ZZC', 'ZZD', 'ZZE'].filter((c) => !used.has(c));

const made = await call('POST', '', {code, minorUnits: 2});
check('create returns 201', made.status === 201, made.status);
const id = made.json?.id;
try {
    let r = await call('POST', '', {code, minorUnits: 2});
    check('duplicate code returns 409', r.status === 409 && r.json?.code === 'DUPLICATE_CODE', r.status);
    for (const [name, body] of [
        ['bad code', {code: 'Z1', minorUnits: 2}],
        ['missing decimals', {code: other}],
        ['null decimals', {code: other, minorUnits: null}],
        ['fractional decimals', {code: other, minorUnits: 2.5}],
        ['too many decimals', {code: other, minorUnits: 9}],
    ]) {
        r = await call('POST', '', body);
        check(`${name} returns 400`, r.status === 400, r.status);
        if (r.status === 201) await call('DELETE', `/${r.json.id}`);
    }
    r = await call('GET', `/${id}`);
    check('view returns the currency', r.status === 200 && r.json?.code === code, r.status);
    r = await call('PUT', `/${id}`, {code, minorUnits: 3});
    check('edit returns 200 with the new value', r.status === 200 && r.json?.minorUnits === 3, r.status);
    r = await call('OPTIONS', '', undefined, {
        Origin: 'http://127.0.0.1:8091', 'Access-Control-Request-Method': 'POST',
    });
    check("coordinator's address is allowed by CORS",
        r.headers.get('access-control-allow-origin') === 'http://127.0.0.1:8091', r.status);
} finally {
    const gone = await call('DELETE', `/${id}`);
    check('delete returns 204', gone.status === 204, gone.status);
}
const after = await call('GET', `/${id}`);
check('deleted currency returns 404', after.status === 404, after.status);

console.log(failed ? `${failed} check(s) failed` : 'All checks passed');
process.exitCode = failed ? 1 : 0;
