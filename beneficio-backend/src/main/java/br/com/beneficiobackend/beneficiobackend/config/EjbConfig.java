package br.com.beneficiobackend.beneficiobackend.config;

import br.com.beneficio.ejb.service.BeneficioServiceRemote;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Properties;

@Configuration
public class EjbConfig {

    @Value("${wildfly.host}")
    private String wildflyHost;

    @Value("${wildfly.port}")
    private int wildflyPort;

    @Value("${wildfly.user}")
    private String wildflyUser;

    @Value("${wildfly.pass}")
    private String wildflyPass;

    @Value("${wildfly.jndi}")
    private String jndiName;

    @Bean
    public BeneficioServiceRemote beneficioServiceRemote() throws Exception {

       

        Properties props = new Properties();

        props.put(Context.INITIAL_CONTEXT_FACTORY, "org.wildfly.naming.client.WildFlyInitialContextFactory");
        props.put(Context.PROVIDER_URL, "http-remoting://" + wildflyHost + ":" + wildflyPort);

        // ENVIO DAS CREDENCIAIS DO USUÁRIO CRIADO NO DOCKER
        props.put(Context.SECURITY_PRINCIPAL, wildflyUser);
        props.put(Context.SECURITY_CREDENTIALS, wildflyPass);

        // Permite lookup simplificado no WildFly
        props.put("jboss.naming.client.ejb.context", true);

        InitialContext ctx = new InitialContext(props);

        return (BeneficioServiceRemote) ctx.lookup(jndiName);
    }

}
