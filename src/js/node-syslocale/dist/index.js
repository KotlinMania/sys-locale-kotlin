    const candidates = [
        './build/Release/syslocale_native.node',
'./build/Debug/syslocale_native.node',
    ];
    let loaded = null;
    let lastErr = null;
    for (const candidate of candidates) {
        try {
            loaded = require(candidate);
            break;
        } catch (err) {
            lastErr = err;
        }
    }
    if (!loaded) {
        throw new Error('Could not load syslocale_native addon: ' + (lastErr ? lastErr.message : 'not found'));
    }
    module.exports = loaded;
