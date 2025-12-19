package com.sbeans;

import java.util.List;
import java.util.Set;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Component("per")
//@Data
@ToString
@Setter //injection
@Getter//Metadata
@ConfigurationProperties(prefix = "org.per")
public class PersonInfo {

	private Integer id;
	private String name;
	private String addrs;
	private Integer age;
	private String email;
	
	
	private String[] favColors;
	private List<String> friends;
	private Set<Long> phones;
	
	private Details detail;

}
