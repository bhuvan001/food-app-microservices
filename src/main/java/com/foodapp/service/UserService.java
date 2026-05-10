package com.foodapp.service;

import com.foodapp.model.User;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

	    private Map<Long, User> users = new HashMap<>();
	        private Long idCounter = 1L;

		    public User createUser(User user) {
			            user.setId(idCounter++);
				            users.put(user.getId(), user);
					            return user;
						        }

		        public List<User> getAllUsers() {
				        return new ArrayList<>(users.values());
					    }

			    public User getUserById(Long id) {
				            return users.get(id);
					        }
}
