package com.example.SpringBootRESTAPI.user;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class UserDaoService {

	private static List<User> users = new ArrayList<User>();
	private static int usersCount = 0;
	static {
		users.add(new User(++usersCount, "Adam", LocalDate.now().minusYears(30)));
		users.add(new User(++usersCount, "Eve", LocalDate.now().minusYears(25)));
		users.add(new User(++usersCount, "Noah", LocalDate.now().minusYears(20)));
	}
	public List<User> findAll() {
		return users;
	}
	public User findOne(int id) {
		return users.stream().filter(Predicate -> Predicate.getId() == id).findFirst().orElse(null);
	}
	public void deleteOne(int id) {
		users.stream().filter(Predicate -> Predicate.getId() == id).findFirst().ifPresent(users::remove);
	}
	
	public User save(User user) {
		user.setId(++usersCount);
		users.add(user);
		return user;
	}
	
}
