package com.flm.config;

import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages = "com" )
@EnableWebMvc
@EnableTransactionManagement
public class Configs {
	
	@Bean
	public LocalSessionFactoryBean sessionFactory() {
		
		LocalSessionFactoryBean sessionFactory= new LocalSessionFactoryBean();
		
		DataSource dataSource = dataSource();
		
		sessionFactory.setDataSource(dataSource);
		sessionFactory.setPackagesToScan("com");
		sessionFactory.setHibernateProperties(properties());
		
		return sessionFactory;
	}
	
	@Bean
    public Properties properties() {
	  
	  Properties properties = new Properties();
	  properties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
	  properties.setProperty("hibernate.show_sql", "true");
	  properties.setProperty("hibernate.hbm2ddl.auto", "update");
	  
	  return properties;
  }
	
	
   @Bean
   public DataSource dataSource() {
	   
	   DriverManagerDataSource  dmds = new DriverManagerDataSource();
	   dmds.setUrl("jdbc:mysql://localhost:3306/spring");
	   dmds.setUsername("root");
	   dmds.setPassword("root");
	   
	   return dmds;
	   
   }
   
   @Bean
   public HibernateTransactionManager hibernateTransactionmanager(SessionFactory sessionFactory) {
	 
	   HibernateTransactionManager  htm = new HibernateTransactionManager(sessionFactory);
	    
	   return htm;
   }

	@Bean
	public InternalResourceViewResolver internalResourceViewResolver() {
		
		InternalResourceViewResolver irvr = new InternalResourceViewResolver();
		irvr.setPrefix("/WEB-INF/views/");
		irvr.setSuffix(".jsp");
		
		return irvr;
	}
}
