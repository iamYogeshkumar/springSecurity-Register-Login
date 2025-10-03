package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.example.demo.entity.UserEntity;
import com.example.demo.repo.UserRepo;

import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepo repo;
	
	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Override
	public UserEntity saveUser(UserEntity user) {
		String encode = passwordEncoder.encode(user.getPassword());
		user.setPassword(encode);
		user.setRole("ROLE_USER");
		UserEntity save = repo.save(user);

		return save;
	}

	@Override
	public void removeSessionMsg() {
		HttpSession session = ((ServletRequestAttributes) (RequestContextHolder.getRequestAttributes())).getRequest()
				.getSession();
		session.removeAttribute("msg");

		/*
		 * RequestContextHolder – What’s that? This is like a helper. It gives you the
		 * current request object. The request object holds all the information about
		 * what the user has sent to the server. Now, to get the session, you need to
		 * get the request object first.
		 * 
		 */
	}

	/*
	 * @Override public void removeSessionMsg(HttpServletRequest req) { HttpSession
	 * session = req.getSession(false); if(session!=null) {
	 * session.removeAttribute("msg"); }
	 */
}
