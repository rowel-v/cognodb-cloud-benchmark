package com.wexa.benchmark.adapters;

public interface GraphDbAdapter extends AutoCloseable {
	
	/** Initializes the connection to the database */
    void connect(String uri, String username, String password);
    
    /** 
     * 1. Data Loading: Ingests the dataset and returns total time/throughput.
     */
    void loadDataset(String datasetPath);
    
    /** 
     * 2. Traversals: Executes a 1, 2, or 3-hop query.
     * @return latency in milliseconds
     */
    long runTraversalQuery(int hops, String startNodeId);
    
    /** 
     * 3. Lookups: Executes a point lookup.
     * @return latency in milliseconds
     */
    long runPointLookup(String nodeId);
    
    /** 
     * 4. Aggregations: Executes a count or group-by query.
     * @return latency in milliseconds
     */
    long runAggregationQuery();
    
    /**
     * 5. Mixed Workload: Sustained read/write mix using concurrent threads.
     */
    void runMixedWorkload(int concurrencyLevel);

	/** Closes the connection cleanly */
    @Override
    void close();
    
}
