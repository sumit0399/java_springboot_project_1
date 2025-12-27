package springtutorial.springtutoprojrct;

import org.modelmapper.ModelMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

    @Bean
    @ConditionalOnProperty( name = "project.mode", havingValue  = "developement")
    public DB  getDevDBBean()
    {
        return new ProdDB();
    }
    @Bean
    @ConditionalOnProperty(name = "project.mode", havingValue= " production" )
    public DB getProdDBBean()
    {
        return new DevDB();
    }
    @Bean
    public ModelMapper getModelMapper{
        return new ModelMapper();
    }
}
