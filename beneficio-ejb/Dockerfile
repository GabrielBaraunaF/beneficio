FROM quay.io/wildfly/wildfly:30.0.1.Final-jdk17

LABEL maintainer="Beneficio EJB Application"
LABEL description="Aplicação EJB de Benefícios rodando no WildFly"

ENV JBOSS_HOME=/opt/jboss/wildfly
ENV DEPLOYMENT_DIR=${JBOSS_HOME}/standalone/deployments

# Criar usuário admin do WildFly
RUN ${JBOSS_HOME}/bin/add-user.sh admin Admin@123 --silent

# Criar usuário de aplicação (necessário para EJB Remoting)
RUN ${JBOSS_HOME}/bin/add-user.sh ejbuser ejbpass123 -a --silent

# Copiar o JAR
COPY target/beneficio-ejb-0.0.1-SNAPSHOT.jar ${DEPLOYMENT_DIR}/

# Copiar o datasource XML
COPY src/main/resources/datasources/beneficio-h2-ds.xml ${DEPLOYMENT_DIR}/

# Arquivos .dodeploy
RUN touch ${DEPLOYMENT_DIR}/beneficio-ejb-0.0.1-SNAPSHOT.jar.dodeploy && \
    touch ${DEPLOYMENT_DIR}/beneficio-h2-ds.xml.dodeploy

# Expor portas
EXPOSE 8080 9990 4447

# Iniciar WildFly exposto
CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0", "-bmanagement", "0.0.0.0"]