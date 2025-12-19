package com;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.PropertySource;

import com.sbeans.PersonInfo;

@SpringBootApplication
@PropertySource(value = "classpath:myFile.yaml")
public class BootIocProj10BulkInjectionApplication {

	public static void main(String[] args) {
		try(ConfigurableApplicationContext ctx = SpringApplication.run(BootIocProj10BulkInjectionApplication.class, args);){
			PersonInfo bean = ctx.getBean("per",PersonInfo.class);
			System.out.println(bean);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
