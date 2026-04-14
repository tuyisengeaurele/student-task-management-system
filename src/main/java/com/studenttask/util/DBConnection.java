package com.studenttask.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Singleton that manages database connection configuration. Loads credentials
 * from db.properties on the classpath.
 */
public class DBConnection {

	private static DBConnection instance;

	private String url;
	private String username;
	private String password;

	private DBConnection() {
		loadProperties();
	}

	/** Thread-safe singleton accessor. */
	public static synchronized DBConnection getInstance() {
		if (instance == null) {
			instance = new DBConnection();
		}
		return instance;
	}

	private void loadProperties() {
		Properties props = new Properties();
		try (InputStream input = Thread.currentThread().getContextClassLoader().getResourceAsStream("db.properties")) {

			if (input == null) {
				throw new RuntimeException("db.properties not found on classpath.");
			}
			props.load(input);

			Class.forName(props.getProperty("db.driver"));
			this.url = props.getProperty("db.url");
			this.username = props.getProperty("db.username");
			this.password = props.getProperty("db.password");

		} catch (Exception e) {
			throw new RuntimeException("Failed to load database configuration.", e);
		}
	}

	/** Returns a new JDBC connection from the configured data source. */
	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, username, password);
	}
}
