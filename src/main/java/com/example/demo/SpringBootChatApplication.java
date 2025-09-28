package com.example.demo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringBootChatApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootChatApplication.class, args);
	}

	
	
	
	
	 @Bean
	    CommandLineRunner init(GroupRepository groupRepository) {
	        return args -> {
	            if (groupRepository.count() == 0) {
	                Group group = new Group();
	                group.setName("Test Group");
	                groupRepository.save(group);
	                System.out.println("Created default group with ID: " + group.getId());
	            }
	        };
	    }
	
	
	
	
	
	
	
	
	
}
