"""Export the normalized transparent icon master to native/container formats.
Requires Pillow. Does not crop or auto-trim the master: transparent margins are intentional.
"""
from pathlib import Path
from io import BytesIO
import struct
from PIL import Image

root = Path(__file__).resolve().parents[1]
resources = root / 'desktop/src/main/resources'
icon = Image.open(resources / 'icon.png').convert('RGBA')
assert icon.size == (1024, 1024)
assert icon.getchannel('A').getbbox() == (100, 100, 924, 924)
slots = [('icp4',16),('icp5',32),('icp6',64),('ic07',128),('ic08',256),('ic09',512),('ic10',1024),('ic11',32),('ic12',64),('ic13',256),('ic14',512)]
chunks = []
for code, size in slots:
    data = BytesIO()
    icon.resize((size,size), Image.Resampling.LANCZOS).save(data, format='PNG')
    payload = data.getvalue()
    chunks.append(code.encode() + struct.pack('>I', len(payload)+8) + payload)
body = b''.join(chunks)
(resources / 'icon.icns').write_bytes(b'icns' + struct.pack('>I', len(body)+8) + body)
icon.save(resources / 'about_icon.png')
for target in [resources / 'icon.ico', root / 'YunX-Desktop.ico']:
    icon.save(target, sizes=[(s,s) for s in [16,32,48,64,128,256]])
for s in [16,32,48,128]:
    icon.resize((s,s), Image.Resampling.LANCZOS).save(root / f'browser-extension/icons/icon{s}.png')
print('Exported ICNS at 16–1024 px with transparent optical padding intact.')
