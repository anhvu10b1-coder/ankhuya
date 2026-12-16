#!/bin/sh
# Render/Railway cap cong qua bien moi truong PORT,
# chay tren may nha / VPS thi mac dinh 8080.
PORT=${PORT:-8080}
sed -i "s/port=\"8080\"/port=\"$PORT\"/" /usr/local/tomcat/conf/server.xml
exec catalina.sh run
