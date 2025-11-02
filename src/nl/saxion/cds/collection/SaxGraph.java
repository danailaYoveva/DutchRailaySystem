package nl.saxion.cds.collection;

import java.util.Comparator;
import java.util.Iterator;

/**
 * A directed, weighted graph data structure with nodes and edges. The graph CAN be disconnected.
 *
 * @param <V> type of the nodes in the graph
 */
public class SaxGraph<V> implements SaxCollection<V> {
    private final SaxHashMap<V, SaxList<DirectedEdge>> edges;
    @Override
    public String toString() {
        return defaultToString(); // Or do we want more info, like connected vertices and preferably weights?
    }

    public SaxGraph(int capacity){
        this.edges = new SaxHashMap<>(capacity);
    }

    /**
     * Determines the number of nodes
     *
     * @return number of nodes
     */
    @Override
    public int getSize() {
        // TODO: implement method
        return edges.getSize();
    }

    @Override
    public void clear() {
        edges.clear();
    }

    @IgnoreCoverage
    @Override
    public String graphViz(String name) {
        // TODO: implement method
        return "";
    }

    /**
     * Gets a list of edges from the given node.
     *
     * @param element the element of the node the edges originate from
     * @return a list of edges which originate from the node with the given element
     */
    public SaxCollection<DirectedEdge> getEdges(V element) {
        // TODO: implement method
        return (SaxCollection<DirectedEdge>) edges.get(element);
    }

    @Override
    public Iterator<V> iterator() {
        return edges.getKeys().iterator();
    }

    /**
     * Add two edges (see addEdge()), effectively connecting from and to in both directions.
     *
     * @param fromValue originating node element
     * @param toValue   connected node element
     * @param weight    weight of the edge
     * @throws IllegalArgumentException if fromValue or toValue is null
     */
    public void addEdgeBidirectional(V fromValue, V toValue, double weight) throws IllegalArgumentException {
        // TODO: implement method
        addEdge(fromValue, toValue, weight);
        addEdge(toValue, fromValue, weight);
    }

    /**
     * Add an edge between two nodes (with given elements) with the given weight.
     * If a node based on fromValue or toValue does not exist, it is automatically added to the graph.
     * <br/><i>Edges are always directed (and always have a weight) i.e. are NOT bidirectional</i>,
     * so adding an edge means that there will only be an edge between from to node, NOT vice versa.
     *
     * @param fromValue originating node element
     * @param toValue   connected node element
     * @param weight    weight of the edge
     * @throws IllegalArgumentException if fromValue or toValue is null
     */
    public void addEdge(V fromValue, V toValue, double weight) throws IllegalArgumentException {
        // TODO: implement method
        if(fromValue == null){
            throw new IllegalArgumentException();
        }
        if(toValue == null){
            throw new IllegalArgumentException();
        }
        if (!edges.containsKey(fromValue)) {
            edges.put(fromValue, new SaxList<>());
        }
        if (!edges.containsKey(toValue)) {
            edges.put(toValue, new SaxList<>());
        }

        DirectedEdge edge = new DirectedEdge(fromValue, toValue, weight);
        edges.get(fromValue).addElement(edge);
    }

    private SaxList<DirectedEdge> getOrCreateList(V fromValue) {
        SaxList<DirectedEdge> list;
        if(edges.containsKey(fromValue)){
            list = edges.get(fromValue);
        } else {
            list = new SaxList<>();
            edges.put(fromValue, list);
        }
        return list;
    }


    /**
     * @return the total weight of (ALL) edges of the graph
     */
    public double getTotalWeight() {
        // TODO: implement method
        double result = 0.0;
        for(V element: edges.getKeys()){
            for(DirectedEdge ed: edges.get(element)){
                result += ed.weight();
            }
        }
        return result;
    }

    /**
     * Execute the Dijkstra algorithm; determine the shortest paths from the start node to all other nodes.
     * Results in a graph where all paths from every node lead to the start node.
     * Edges are NOT bidirectional.
     *
     * @param startNode the node to start searching from
     * @return a new graph which only contains the edges which comprise all shortest paths to the start node
     * @throws IllegalArgumentException if startNode is null or not part of the graph
     */
    public SaxGraph<V> shortestPathsDijkstra(V startNode) throws IllegalArgumentException {
        // TODO: implement method
        if(startNode == null){
            throw new IllegalArgumentException();
        }
        if(!edges.getKeys().contains(startNode)){
            throw new IllegalArgumentException();
        }
        SaxHashMap<V, Double> distances = new SaxHashMap<>();
        SaxHashMap<V, V> previous = new SaxHashMap<>();

        SaxHeap<Tuple<V, Double>> priorityQueue = new SaxHeap<>(
                Comparator.comparing(Tuple::getValue)
        );
        for (V node : edges.getKeys()) {
            distances.put(node, Double.MAX_VALUE);
            previous.put(node, null);
        }

        if(distances.containsKey(startNode)){
            distances.updateValue(startNode, 0.0);
        } else {
            distances.put(startNode, 0.0);
        }
        priorityQueue.push(new Tuple<>(startNode, 0.0));
        while(priorityQueue.getSize() != 0){
            Tuple<V, Double> currentTuple = priorityQueue.pop();
            V u = currentTuple.getKey();
            double d = currentTuple.getValue();

            if (d > distances.get(u)) {
                continue;
            }
            for(DirectedEdge directedEdge: edges.get(u)){
                V v = directedEdge.to;
                double weight = directedEdge.weight;

                double newDistance = weight + distances.get(u);
                if(newDistance < distances.get(v)){
                    if(distances.containsKey(v)){
                        distances.updateValue(v, newDistance);
                    } else {
                        distances.put(v, newDistance);
                    }
                    if(previous.containsKey(v)){
                        previous.updateValue(v,u);
                    } else {
                        previous.put(v,u);
                    }
                    priorityQueue.push(new Tuple<>(v, newDistance));
                }
            }


        }
        SaxGraph<V> resultGraph = new SaxGraph<>(edges.getKeys().getSize());
        for(V node: edges.getKeys()){
            V previousNode = previous.get(node);
            if(previousNode != null){
                double weight = distances.get(node) - distances.get(previousNode);
                resultGraph.addEdge(previousNode, node, weight);
            }
        }

        return resultGraph;
    }

    /**
     * Do a depth first traversal though the graph.
     *
     * @param startNode node to start searching
     * @return the list of edges
     * @throws IllegalArgumentException if startNode is null
     */
    public SaxList<DirectedEdge> depthFirstTraversal(V startNode) throws IllegalArgumentException {
        // TODO: implement method
        if(startNode == null){
            throw new IllegalArgumentException();
        }
        SaxList<DirectedEdge> result = new SaxList<>();
        SaxList<V> visited = new SaxList<>();
        SaxStack<V> toVisit = new SaxStack<>();
        toVisit.push(startNode);
        while(toVisit.getSize() != 0){
            V next = toVisit.pop();
            if(!visited.contains(next)){
                visited.addElement(next);
                for(DirectedEdge directedEdge: edges.get(next)){
                    if(!visited.contains(directedEdge.to)){
                        result.addElement(directedEdge);
                        toVisit.push(directedEdge.to);
                    }
                }
            }
        }
        return result;
    }

    /**
     * Do a depth first search though the graph.
     *
     * @param startNode node to start searching
     * @param endNode   node to stop searching or null if all nodes must be returned
     * @return the list of edges
     * @throws IllegalArgumentException if startNode is null or startNode or endNode are not part of this graph
     */
    public SaxList<DirectedEdge> depthFirstSearch(V startNode, V endNode) throws IllegalArgumentException {
        // TODO: implement method
        if(startNode == null || !edges.containsKey(startNode) || ! edges.containsKey(endNode)){
            throw new IllegalArgumentException();
        }
        SaxList<DirectedEdge> result = new SaxList<>();
        SaxList<V> visited = new SaxList<>();
        SaxStack<V> toVisit = new SaxStack<>();

        SaxHashMap<V, V> predecessor = new SaxHashMap<>();
        toVisit.push(startNode);
        predecessor.put(startNode, null);
        while(toVisit.getSize() != 0){
            V next = toVisit.pop();
            if (next.equals(endNode)) {
                SaxList<DirectedEdge> path = new SaxList<>();
                V currentNode = endNode;
                while(currentNode != null && currentNode != startNode){
                    V pred = predecessor.get(currentNode);
                    if(pred == null){
                        break;
                    }
                    for(DirectedEdge edge: edges.get(pred)){
                        if(edge.to.equals(currentNode)){
                            path.addElementAt(edge, 0);
                            break;
                        }
                    }
                    currentNode = pred;
                }
                return path;
            }
            if(!visited.contains(next)){
                visited.addElement(next);
                if(edges.containsKey(next)){
                    for(DirectedEdge directedEdge: edges.get(next)){
                        if(!visited.contains(directedEdge.to)){
                            if (!predecessor.containsKey(directedEdge.to)) {
                                predecessor.put(directedEdge.to, next); // Only call put() once per neighbor
                                toVisit.push(directedEdge.to);
                            }
                        }
                    }
                }

            }
        }
        return new SaxList<>();

    }

    /**
     * Return a list of all edges.
     *
     * @return all edges in this graph
     */
    public SaxList<DirectedEdge> getEdges() {
        // TODO: implement method
        SaxList<DirectedEdge> result = new SaxList<>();
        for(V node: edges.getKeys()){
            for(DirectedEdge edge: edges.get(node)){
                result.addElement(edge);
            }
        }
        return result;
    }

    /**
     * Determine the minimal cost (total weight) of edges which are necessary to connect all nodes.
     * A disconnected graph will still be disconnected, but the algorithm finds the MCST for each component
     * (forming a Minimum Cost Forest).
     *
     * @return the MCST graph (a copy)
     */
    public SaxGraph<V> minimumCostSpanningTree() {
        SaxGraph<V> graphResult = new SaxGraph<>(edges.getSize());
        SaxList<V> allVisited = new SaxList<>();
        Comparator<DirectedEdge> edgeComparator = Comparator.comparingDouble(e -> e.weight);

        for (V startNode : edges.getKeys()) {
            if (!allVisited.contains(startNode)) {
                SaxHeap<DirectedEdge> priorityQueue = new SaxHeap<>(edgeComparator);
                V root = startNode;
                allVisited.addElement(root);
                for (DirectedEdge edge : edges.get(root)) {
                    priorityQueue.push(edge);
                }

                while (priorityQueue.getSize() != 0) {
                    DirectedEdge lightestEdge = priorityQueue.pop();
                    V u = lightestEdge.from;
                    V v = lightestEdge.to;

                    if (!allVisited.contains(v)) {
                        graphResult.addEdge(u, v, lightestEdge.weight);
                        allVisited.addElement(v);

                        for (DirectedEdge edge : edges.get(v)) {
                            if (!allVisited.contains(edge.to)) {
                                priorityQueue.push(edge);
                            }
                        }
                    }
                }
            }
        }

        return graphResult;
    }



    /**
     * Determine the minimal trip length of a tour of all nodes.
     *
     * @param nodes nodes to visit
     * @return a list of routes (a list of all edges which comprise a single route) which form the whole trip
     */
    public SaxQueue<SaxList<DirectedEdge>> roundTrip(SaxList<V> nodes, Estimator<V> estimator) {
        if (nodes == null || estimator == null) {
            throw new IllegalArgumentException("nodes and estimator must not be null");
        }

        SaxQueue<SaxList<DirectedEdge>> result = new SaxQueue<>();
        int numNodes = nodes.getSize();

        if (numNodes == 0) {
            return result; // empty trip
        }

        // Build a cyclic tour: for each node i, find path to node (i+1) mod numNodes
        for (int i = 0; i < numNodes; i++) {
            V startNode = nodes.getElementAt(i);
            V endNode = nodes.getElementAt((i + 1) % numNodes); // wrap to first node for last segment
            SaxList<DirectedEdge> path = shortestPathAStar(startNode, endNode, estimator);
            result.push(path);
        }
        return result;
    }

    /**
     * Execute the A* algorithm to determine the shortest path from startNode to endNode.
     *
     * @param startNode the node to start searching
     * @param endNode   the target node
     * @param estimator a (handler) function to estimate the distance (weight) between two nodes or null if no estimator
     * @return a list of edges (from start to end) which comprise the shortest path from startNode to endNode. An empty list will be returned if no path can be found
     * @throws IllegalArgumentException if any parameter is null
     */
    public SaxList<DirectedEdge> shortestPathAStar(V startNode, V endNode, Estimator<V> estimator)
            throws IllegalArgumentException {
        if(startNode == null || endNode == null || estimator == null){
            throw new IllegalArgumentException();
        }

        SaxHashMap<V, Double> gScores = new SaxHashMap<>(400);
        SaxHashMap<V, Double> fScores = new SaxHashMap<>(400);
        SaxHashMap<V, V> predecessor = new SaxHashMap<>(400);

        SaxHeap<Tuple<V, Double>> priorityQueue = new SaxHeap<>(
                Comparator.comparing(Tuple::getValue)
        );
        for (V node : edges.getKeys()) {
            gScores.put(node, Double.MAX_VALUE);
            fScores.put(node, Double.MAX_VALUE);
            predecessor.put(node, null);
        }

        if(!gScores.containsKey(startNode)){
            gScores.put(startNode, 0.0);
        } else {
            gScores.updateValue(startNode, 0.0);
        }

        if(!fScores.containsKey(startNode)){
            fScores.put(startNode, estimator.estimate(startNode, endNode));
        } else {
            fScores.updateValue(startNode, estimator.estimate(startNode, endNode));
        }

        priorityQueue.push(new Tuple<>(startNode, fScores.get(startNode)));

        while (priorityQueue.getSize() !=  0) {
            Tuple<V, Double> currentTuple = priorityQueue.pop();
            V current = currentTuple.getKey();
            double currentFScore = currentTuple.getValue();

            if (current.equals(endNode)) {
                return reconstructPathAStar(startNode, endNode, predecessor);
            }

            if (currentFScore > fScores.get(current)) {
                continue;
            }

            for (DirectedEdge edge : edges.get(current)) {
                V neighbor = edge.to;
                double currentGScore = gScores.get(current) + edge.weight;

                if (currentGScore < gScores.get(neighbor)) {
                    double hScore = estimator.estimate(neighbor, endNode);
                    double newFScore = currentGScore + hScore;

                    if (predecessor.containsKey(neighbor)) {
                        predecessor.updateValue(neighbor, current);
                        gScores.updateValue(neighbor, currentGScore);
                        fScores.updateValue(neighbor, newFScore);
                    } else {
                        predecessor.put(neighbor, current);
                        gScores.put(neighbor, currentGScore);
                        fScores.put(neighbor, newFScore);
                    }

                    priorityQueue.push(new Tuple<>(neighbor, newFScore));
                }
            }
        }

        return new SaxList<>();

    }
    private SaxList<DirectedEdge> reconstructPathAStar(V startNode, V endNode, SaxHashMap<V, V> predecessor) {
        SaxList<DirectedEdge> path = new SaxList<>();
        V current = endNode;

        while (current != null && !current.equals(startNode)) {
            V pred = predecessor.get(current);
            if (pred == null) break;

            for (DirectedEdge edge : edges.get(pred)) {
                if (edge.to.equals(current)) {
                    path.addElementAt(edge, 0);
                    break;
                }
            }
            current = pred;
        }

        return path;
    }



    @FunctionalInterface
    public interface Estimator<T> {
        double estimate(T current, T target);
    }


    /**
     * A directed edge in the graph.
     */
    public final class DirectedEdge {
        private final V from;
        private final V to;
        private final double weight;
        /**
         * @param from   from node
         * @param to     to node
         * @param weight weight
         */
        DirectedEdge(V from, V to, double weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }

        public V from() {
            return this.from;
        }

        public V to() {
            return this.to;
        }

        public double weight() {
            return this.weight;
        }

        @Override
        public String toString() {
            return this.from + " - " + this.to + ", weight " + this.weight;
        }
    }
}
