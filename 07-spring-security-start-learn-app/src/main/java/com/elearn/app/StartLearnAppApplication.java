package com.elearn.app;

import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;

import com.elearn.app.entities.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.elearn.app.config.AppConstants;
import com.elearn.app.entities.User;
import com.elearn.app.repositories.RoleRepo;
import com.elearn.app.repositories.UserRepo;

@SpringBootApplication
public class StartLearnAppApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(StartLearnAppApplication.class, args);
	}

	@Autowired
	private UserRepo userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private RoleRepo roleRepo;
	
	@Override
	public void run(String... args) throws Exception {

///**		
		//AtomicReference<Role> roleRef = new AtomicReference<Role>();
		Role role1 = new Role();
		role1.setId(1);
		role1.setRoleName(AppConstants.ROLE_ADMIN);
		
		Role role2 = new Role();
		role2.setId(2);
		role2.setRoleName(AppConstants.ROLE_GUEST);
		
		
		//Creating Roles in DB
		roleRepo.findByRoleName(AppConstants.ROLE_ADMIN)
				.ifPresentOrElse(role ->{
					System.out.println(role.getRoleName() + 
							"already in database");
					role1.setId(role.getId());
				}, ()->{
					roleRepo.save(role1);
				});
		
		
		roleRepo.findByRoleName(AppConstants.ROLE_GUEST)
		.ifPresentOrElse(role ->{
			System.out.println(role.getRoleName() + 
					"already in database");
			role2.setId(role.getId());
		}, ()->{
			roleRepo.save(role2);
		});
		  
		User user = new User();
		user.setUserId("1");
		user.setName("ram");
		user.setEmail("abc@gmail.com");
		user.setPassword(passwordEncoder.encode("abc"));
		user.setActive(true);
		user.setAbout("User 1 is Created");
		user.setActive(true);
		user.setCreatedAt(new Date());
		user.setEmailVerified(true);
		
		user.assignRole(role1);
		user.assignRole(role2);
		userRepo.findByEmail(user.getEmail())
				.ifPresentOrElse(existingUser ->{
					System.out.println("Existing User :"+existingUser.getEmail());
				}, ()->{
					userRepo.save(user);
					System.out.println("User Created : "+user.getEmail());
				}
				);
		
		User user1 = new User();
		user1.setUserId("2");
		user1.setName("shyam");
		user1.setEmail("shyam@gmail.com");
		user1.setPassword(passwordEncoder.encode("abc")); 
		user1.setActive(true);
		user1.setAbout("User 2 is Created");
		user1.setActive(true);
		user1.setCreatedAt(new Date());
		user1.setEmailVerified(true);
		user1.assignRole(role2);  
		
		userRepo.findByEmail(user1.getEmail()) 
				.ifPresentOrElse(existingUser ->{
					System.out.println("Existing User :"+existingUser.getEmail());
				}, ()->{
					userRepo.save(user1);
					System.out.println("User Created : "+user1.getEmail());
				}
				);
		
		
		User user2 = new User();
		user2.setUserId("3");
		user2.setName("dharam");
		user2.setEmail("dharam@gmail.com");
		user2.setPassword(passwordEncoder.encode("abc")); 
		user2.setActive(true);
		user2.setAbout("User 3 is Created");
		user2.setActive(true);
		user2.setCreatedAt(new Date());
		user2.setEmailVerified(true);
		user2.assignRole(role2);  
		
		userRepo.findByEmail(user2.getEmail()) 
				.ifPresentOrElse(existingUser ->{
					System.out.println("Existing User :"+existingUser.getEmail());
				}, ()->{
					userRepo.save(user2);
					System.out.println("User Created : "+user1.getEmail());
				}
				);
		//**/  
	}

}
