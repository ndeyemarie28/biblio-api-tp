package sn.ucad.biblioapi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration   // classe qui DÉCLARE des beans
public class InspectionConteneur {

    private static final Logger log = LoggerFactory.getLogger(InspectionConteneur.class);

    @Bean   // ce que renvoie cette méthode devient un bean géré par Spring
    public ApplicationRunner inspecter(ApplicationContext contexte) {
        return args -> {   // ce code s'exécute une fois l'application démarrée
            String[] noms = contexte.getBeanDefinitionNames();
            log.info("Nombre total de beans dans le conteneur : {}", noms.length);
            log.info("--- Mes beans (sn.ucad) ---");
            for (String nom : noms) {
                Object bean = contexte.getBean(nom);
                String paquet = bean.getClass().getPackageName();
                if (paquet.startsWith("sn.ucad")) {
                    log.info("  {} -> {}", nom, bean.getClass().getSimpleName());
                }
            }
        };
    }
}