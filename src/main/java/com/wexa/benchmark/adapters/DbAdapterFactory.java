package com.wexa.benchmark.adapters;

public class DbAdapterFactory {

	public static GraphDbAdapter create(String dbType) {
		return switch (dbType.toLowerCase()) {
		case "cognodb" -> new CognoDbAdapter();
		// You will uncomment and implement these next:
		// case "neo4j" -> new Neo4jAdapter();
		// case "memgraph" -> new MemgraphAdapter();
		// case "falkordb" -> new FalkorDbAdapter();
		default -> throw new IllegalArgumentException("Unsupported database type: " + dbType);
		};
	}

}
