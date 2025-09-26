package husj.referencia.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "APP Datos Referencia",
                description = "Aplicación para generación de datos en referencia",
                version = "1.0.0",
                contact = @Contact(
                        name = "Jorge Ibarra",
                        url = "https://hospitalsanjose.gov.co/",
                        email = "jorgeibarra87@gmail.com"
                )
        )
//        servers = {
//                @Server(
//                        description = "Servidor de Producción",
//                        url = "http://192.168.22.148:8080"
//                ),
//                @Server(
//                        description = "Servidor Desarrollo",
//                        url = "http://localhost:8080"
//                )
//        }
)

public class SwaggerConfig {

}
