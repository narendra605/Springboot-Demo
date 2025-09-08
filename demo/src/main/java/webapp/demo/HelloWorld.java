package webapp.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

	
	@RequestMapping("/")
	public String disp() {
		
		return "Hello, Welcome to home page";
		
		

	}

}
