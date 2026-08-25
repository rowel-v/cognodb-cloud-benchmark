package com.wexa.benchmark.adapters;

import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;

public class CognoDbAdapter implements GraphDbAdapter {
	
	private Driver driver;

	@Override
	public void connect(String uri, String username, String password) {
		// CognoDB uses the Bolt protocol via the Neo4j driver
        this.driver = GraphDatabase.driver(uri, AuthTokens.basic(username, password));
        driver.verifyConnectivity();
        System.out.println("Successfully connected to CognoDB.");
	}

	@Override
	public void loadDataset(String datasetPath) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public long runTraversalQuery(int hops, String startNodeId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public long runPointLookup(String nodeId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public long runAggregationQuery() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void runMixedWorkload(int concurrencyLevel) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void close() {
		if (driver != null) {
            driver.close();
            System.out.println("Connection to CognoDB closed.");
        }
	}

}
