const fs = require('fs');
const path = require('path');

function removeBom(dir) {
    const files = fs.readdirSync(dir);
    for (const file of files) {
        const fullPath = path.join(dir, file);
        const stat = fs.statSync(fullPath);
        if (stat.isDirectory()) {
            removeBom(fullPath);
        } else if (fullPath.endsWith('.java')) {
            let buffer = fs.readFileSync(fullPath);
            if (buffer.length >= 3 && buffer[0] === 0xEF && buffer[1] === 0xBB && buffer[2] === 0xBF) {
                console.log('Fixed encoding for:', fullPath);
                buffer = buffer.slice(3);
                fs.writeFileSync(fullPath, buffer);
            }
        }
    }
}

removeBom(path.join(__dirname, 'src'));
console.log('Finished checking Java file encodings.');
