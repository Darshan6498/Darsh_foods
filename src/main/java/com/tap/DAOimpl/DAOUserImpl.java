package com.tap.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnections;

public class DAOUserImpl implements UserDAO {

	private String INSERT = "INSERT into `user` (`username`,`password`,`email`,`phone`,`address`,`role`,`createdDate`,`lastLoginDate`) values (?,?,?,?,?,?,?,?)";
	private String Update = "UPDATE `user` set `password`= ?  where `userid`=? ";
	private String SELECT = "SELECT * FROM `user` WHERE `userid`=? ";
	private String selectall = "select * from `user` ";
	private String DELETE = "DELETE FROM `user` WHERE `userid` = ?";

	// **** NEW METHOD FOR LOGIN AUTHENTICATION ****
	public User getUser(String username, String password) {
		User user = null;
		String query = "SELECT * FROM `user` WHERE `username` = ? AND `password` = ?";
		try (Connection connection = DBConnections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(query)) {

			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);

			ResultSet rs = preparedStatement.executeQuery();

			if (rs.next()) {
				user = new User(rs.getInt("userid"), rs.getString("username"), rs.getString("password"),
						rs.getString("email"), rs.getString("phone"), rs.getString("address"), rs.getString("role"),
						rs.getTimestamp("createdDate"), rs.getTimestamp("lastLoginDate"));
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return user; // Returns the User object if found, otherwise returns null
	}

	@Override
	public List<User> getAllUsers() {
		List<User> list = new ArrayList<User>();
		try (Connection connection = DBConnections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(selectall);) {

			ResultSet res = preparedStatement.executeQuery();
			while (res.next()) {
				list.add(new User(res.getInt("userid"), res.getString("username"), res.getString("password"),
						res.getString("email"), res.getString("phone"), res.getString("address"), res.getString("role"),
						res.getTimestamp("createdDate"), res.getTimestamp("lastLoginDate")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public void getUser(int id) {
		User u;
		try (Connection connection = DBConnections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(SELECT);) {
			preparedStatement.setInt(1, id);
			ResultSet res = preparedStatement.executeQuery();
			while (res.next()) {
				int userid = res.getInt("userid");
				String username = res.getString("username");
				String password = res.getString("password");
				String email = res.getString("email");
				String phone = res.getString("phone");
				String address = res.getString("address");
				String role = res.getString("role");
				Timestamp date = res.getTimestamp("createdDate");
				Timestamp dat = res.getTimestamp("lastLoginDate");
				u = new User(userid, username, password, email, phone, address, role, date, dat);
				System.out.println(u);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void addUser(User user) {
		try (Connection connection = DBConnections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(INSERT);) {
			preparedStatement.setString(1, user.getUserName());
			preparedStatement.setString(2, user.getPassword());
			preparedStatement.setString(3, user.getEmail());
			preparedStatement.setString(4, user.getPhone());
			preparedStatement.setString(5, user.getAddress());
			preparedStatement.setString(6, user.getRole());
			preparedStatement.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			preparedStatement.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			int res = preparedStatement.executeUpdate();
			System.out.println(res);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void updateUser(User user) {
		try (Connection connection = DBConnections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(Update);) {
			preparedStatement.setString(1, user.getPassword());
			preparedStatement.setInt(2, user.getUserId()); // Corrected parameter index
			int res = preparedStatement.executeUpdate();
			System.out.println(res);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void deleteUser(int id) {
		try (Connection connection = DBConnections.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(DELETE)) {
			preparedStatement.setInt(1, id);
			int result = preparedStatement.executeUpdate();
			if (result > 0) {
				System.out.println("Successfully deleted user with id: " + id);
			} else {
				System.out.println("No user found with id: " + id);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}

