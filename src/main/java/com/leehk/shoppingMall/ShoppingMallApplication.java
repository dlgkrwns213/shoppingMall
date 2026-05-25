package com.leehk.shoppingMall;

import com.leehk.shoppingMall.global.config.AesProperties;
import com.leehk.shoppingMall.global.config.AssignmentProperties;
import com.leehk.shoppingMall.global.config.InBoundProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties({
		AesProperties.class,
		AssignmentProperties.class,
		InBoundProperties.class,
})
public class ShoppingMallApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShoppingMallApplication.class, args);
	}

}
