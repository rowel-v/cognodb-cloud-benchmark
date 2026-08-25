package com.wexa.benchmark.core;

import com.wexa.benchmark.adapters.DbAdapterFactory;
import com.wexa.benchmark.adapters.GraphDbAdapter;

import io.github.cdimascio.dotenv.Dotenv;

public class Main {

	public static void main(String[] args) {

		System.out.println("Starting Wexa AI Benchmark Suite...");

		Dotenv dotenv = Dotenv.load();
		String uri = dotenv.get("COGNODB_URI");
		String username = dotenv.get("COGNODB_USERNAME");
		String password = dotenv.get("COGNODB_PASSWORD");

		if (uri == null || password == null) {
			System.err.println("Error: Missing credentials in .env file.");
			return;
		}

		// 2. Instantiate and connect using the Factory
		try (GraphDbAdapter db = DbAdapterFactory.create("cognodb")) {

			db.connect(uri, username, password);

			// We will call your workload methods here next, for example:
			// System.out.println("Starting Data Load...");
			// db.loadDataset("dataset/social_network.csv");

			// System.out.println("Starting Traversals...");
			// db.runTraversalQuery(2, "node_123");

		} catch (Exception e) {
			System.err.println("Benchmark run failed:");
			e.printStackTrace();
		}

	}

}
