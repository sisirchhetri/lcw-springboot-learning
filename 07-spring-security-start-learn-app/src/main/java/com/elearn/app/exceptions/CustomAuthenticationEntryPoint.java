package com.elearn.app.exceptions;

import java.io.IOException;
import java.io.PrintWriter;

import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint{

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException, ServletException {
		
		
		CustomMessage msg = new CustomMessage();
		msg.setMessage("Invalid Details! "+authException.getMessage());
		msg.setSuccess(false);
		
		PrintWriter printWriter = response.getWriter();
		//ServletOutputStream outputStream = response.getOutputStream();
		
		response.setContentType(MediaType.APPLICATION_JSON_VALUE);
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		
//		if(authException instanceof BadCredentialsException) {
//			msg.setMessage("Invalid Credentials!!");
//		}else {
//			msg.setMessage("Unauthorised Request");
//		}
		
		ObjectMapper mapper = new ObjectMapper();
		String jsonObject = mapper.writeValueAsString(msg);
//		mapper.writeValue(printWriter, jsonObject);
		
		printWriter.println(jsonObject);
		
//		authException.printStackTrace();
		
	}

}
