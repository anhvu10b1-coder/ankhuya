# Chay An Khuya tren cac nen tang Docker (Render, Railway, Fly.io, VPS...)
#
# Truoc khi deploy:
#   1. Mo NetBeans, Clean and Build de tao file dist/ankhuya.war
#   2. Day ca thu muc project (kem dist/ankhuya.war) len GitHub
#      (neu dist bi .gitignore chan thi dung: git add -f dist/ankhuya.war)
#   3. Dat 3 bien moi truong DB_URL, DB_USER, DB_PASS tro toi database MySQL that
# Chi tiet tung buoc xem trong DEPLOY.md.
FROM tomcat:10.1-jdk21

# Bo cac webapp mac dinh cua Tomcat, chi chay An Khuya o duong dan goc /
RUN rm -rf /usr/local/tomcat/webapps/*
COPY dist/ankhuya.war /usr/local/tomcat/webapps/ROOT.war
COPY docker-entrypoint.sh /usr/local/tomcat/docker-entrypoint.sh
RUN chmod +x /usr/local/tomcat/docker-entrypoint.sh

EXPOSE 8080
ENTRYPOINT ["/usr/local/tomcat/docker-entrypoint.sh"]
