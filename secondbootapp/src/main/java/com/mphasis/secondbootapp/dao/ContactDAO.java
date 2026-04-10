package com.mphasis.secondbootapp.dao;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mphasis.secondbootapp.model.Contact;
@Repository
public class ContactDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public List<Contact> findAll() {
		String query = "select *from contacts";
		return jdbcTemplate.query(query, new BeanPropertyRowMapper<Contact>(Contact.class));
	}

	public Contact findById(String id) {
		String query = "Select * from contacts where id=? ";
		Object[] params = { id };
		return jdbcTemplate.queryForObject(query, new BeanPropertyRowMapper<Contact>(Contact.class), id);

	}

	public int save(Contact contact) {
		String query = "Insert into contacts(id,name,email) values(?,?,?)";
		int n = jdbcTemplate.update(query, contact.getId(),contact.getName(),contact.getEmail());
		return n;

	}

	public int updateEmail(String id, String email) {
		String query = "update contacts set email=?  where id=? ";
		int n = jdbcTemplate.update(query, email, id);
		return n;
	}

	public int delete(String id) { 
		String query = "Delete from contacts where id=? ";
		int n = jdbcTemplate.update(query, id);
		return n;
	}
}