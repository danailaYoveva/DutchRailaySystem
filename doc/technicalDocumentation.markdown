# Technical Documentation
## by Danaila Yoveva - 562606

### 1. Class Diagram

![Class Diagram](images/classDiagramCDS.jpg)

The class diagram above shows the main classes of the railway track manager application and their relationships. It includes
the three main interfaces: SaxCollection, SaxOrderedCollection and SaxIndexedCollection. The last two are extension of the first one,
but the SaxIndexedCollection is for classes with indexed elements and SaxOrderedCollection is for classes which can grow and shrink
and the order of their elements matters.
For SaxList the class Node is necessary to be able to track all the elements in the list, which means that the SaxList can either contain
0 or many of them, and the Node itself can belong to many or 0 SaxLists. SaxQueue and SaxStack both use SaxList to store their elements,
as they are based on the linked list structure.
SaxHeap on another hand uses SaxArrayList to store its elements, as the index of the elements matter for the heap structure.
SaxBinarySearchTree uses the class TreeNode to keep track of its elements, as each TreeNode can have 0, 1 or 2 children and
the SaxBinarySearchTree itself can have 0 or many TreeNodes. Each TreeNode can be part of 0 or many SaxBinarySearchTrees.
SaxHashMap on the other hand uses an array of Tuple objects, because the Tuple class stores both the key and the value of each entry in the map.
The SaxHashMap can have 0 or many Tuples, while each Tuple can belong to 0 or many SaxHashMaps.
Finally, the SaxGraph uses the SaxHashMap to store its nodes(as keys) and SaxList of edges(as values) which help lead to another node in the graph.
So the SaxGraph has one SaxHashMap, while each SaxHashMap can belong to 0 or many SaxGraphs.
The main application itself uses the SaxGraph to represent the railway network, as well as SaxLists to store stations and tracks
which get read from the CSV files provided. It also uses the records Station and Track to represent each station and track in the application.
Station stores its coordinates through the Coordinate record, which contains the x and y values for each station.
The class city is used by the application for easier access to the coordinates and use them in the graphical representation of the railway network.

### 2. Explanations

* ### Classes <br>

**Application** - The main class of the application which contains the game loop and menu to access all functionalities.
It opens the window for the graphical representation of the railway network. Lets the user search for stations, find the shortest routes and round trips,
find the minimum cost spanning tree and displays them graphically. It reads from the two csv files the infromation about
the stations and tracks and adds them to
SaxArrayLists. It is where the program does the logic of calculating the
coordinates of the stations on the map and their routes and takes the result from the methods already in the SaxGraph class
and displays it on the map.<br>
**Station** - A record representing a railway station, containing its code, name, type and coordinates. <br>
**Track** - A record representing a railway track between two stations, containing the codes of the two stations and the length of the track. <br>
**Coordinate** - A record representing the coordinates of a station, containing its x and y values. <br>
**City** - A class representing a city with its name and coordinates, used for graphical representation. <br>
**SaxCollection** - An interface representing a generic collection of elements<br>
**SaxIndexedCollection** - An interface extending SaxCollection for collections with indexed elements<br>
**SaxOrderedCollection** - An interface extending SaxCollection for collections where the order of elements matters<br>
**SaxList** - A class implementing a doubly linked list, used for storing elements starting from 0 index. It can
grow and shrink dynamically, contain any type of elements and allows adding, removing and accessing elements by index. In its
sort() method it uses the Selection sort algorithm.<br>
**Node** - A class representing a node in the SaxList, containing the element and references to the previous and next nodes. <br>
**SaxArrayList** - A class implementing an array-based list, used for storing elements in a fixed-size or not-fixed size array.
It allows adding, removing and accessing elements by index and also can contain any type of elements. Sorts those elements inside of it
through Quicksort. Finds the index of an element through either linear or binary search depending on the fact whether the list
is sorted or not.<br>
**SaxHashMap** - A class implementing a hash map, used for storing key-value pairs. It allows adding, removing and accessing values by key.
It uses an array of Tuple objects to store the entries. <br>
**Tuple** - A class representing a key-value pair in the SaxHashMap, containing the key and value. It allows for two Tuples to be
compared through both the key and the value for accurate results.<br>
**SaxBinarySearchTree** - A class implementing a binary search tree, used for storing elements in a sorted order. It allows adding, removing and accessing elements.
It uses TreeNode objects to represent each node in the tree. It allows to check whether it is balanced or not. <br>
**TreeNode** - A class representing a node in the SaxBinarySearchTree, containing the element and references to the left and right children. <br>
**SaxQueue** - A class implementing a queue, used for storing elements in a first-in-first-out order. It uses a SaxList to store its elements and allows adding and removing elements from the queue. <br>
**SaxStack** - A class implementing a stack, used for storing elements in a last-in-first-out order. It uses a SaxList to store its elements and allows adding and removing elements from the stack. <br>
**SaxHeap** - A class implementing a min-heap, used for storing elements in a specific order based on priority. In this case it is used to store
the elements in ascending order. It uses a SaxArrayList to store its elements and allows adding and removing elements from the heap. <br>
**SaxGraph** - A class implementing a graph, which stores nodes and edges that connects them. It uses a SaxHashMap to store the nodes(as keys) and SaxList of edges(as values).
It allows adding and removing nodes and edges, as well as accessing the neighbors of a node. It helps find the shortest path from one
node to another using Dijkstra's algorithm or A* algorithm, finding the minimum cost spanning tree using Prim's algorithm and determine the minimal trip length of a tour of all nodes.
It also does a depth-first search and can depth-first traverse the graph. <br>
<br>

* ### Source Reference <br>
### Lessons <br>
The idea of using a SaxHashMap<V, SaxList<DirectedEdge>> to represent the graph structure in SaxGraph class
was taken from the lessons.
In the lessons we also received some peaces of code for the following methods in SaxGraph:<br>
- SaxGraph.getEdges()<br>
- SaxGraph.iterator()<br>
- SaxGraph.addEdge()/.addBidirectionalEdge()<br>
- SaxGraph.getSize()<br>

### Discussions with classmates <br>
The idea of using a Tuple inside the HashMap to store both the key and the value of each entry was discussed with
my classmate Raya, who also implemented the SaxHashMap class using Tuples.<br>

### Online resources <br>
- For the idea of the iterator in the SaxBinarySearchTree class was to use SaxStack to keep track of the nodes during the traversal.
This idea was taken from the following resource: <br>
https://stackoverflow.com/questions/4581576/implementing-an-iterator-over-a-binary-search-tree<br>
- For the formulas to calculate the coordinates of the stations in the graphical representation of the railway network,
I used the following resource: <br>
https://dev.to/theplebdev/using-linear-interpolation-to-map-android-touch-screen-values-to-opengls-coordinate-system-4nc5#lin<br>
- For the implementation of Dijkstra's algorithm in the SaxGraph class, I used the following resource: <br>
https://www.geeksforgeeks.org/dsa/dijkstras-shortest-path-algorithm-greedy-algo-7/<br>
- For the implementation of A* algorithm in the SaxGraph class, I used the following resource: <br>
https://www.geeksforgeeks.org/dsa/a-search-algorithm/

### School resources <br>
The following methods were created with the help of the uploaded slides in Brightspace:
- Linear/Binary search, Selection sort, Insertion sort and Quicksort in SaxArrayList and SaxList class - Slides Week 2<br>
- Breadth-First Search and Breadth-First Traversal in SaxGraph class - Slides Week 6<br>

The following videos are taken from the Brightspace lessons and were used in the creation of the corresponding methods:
- Dijkstra's Algorithm in SaxGraph class - https://www.youtube.com/watch?v=bZkzH5x0SKU<br>
- Minimum Cost Spanning Tree (Prim's Algorithm) in SaxGraph class - https://www.youtube.com/watch?v=5M7bOXrn54A<br>
- A* Algorithm in SaxGraph class - https://www.youtube.com/watch?v=-L-WgKMFuhE<br>
- Quicksort in SaxArrayList class - https://media.saxion.nl/media/Quicksort%20for%20Software%20Engineers/1_2uzyqlbr<br>
- Min-heap implementation in SaxHeap class - https://media.saxion.nl/media/CDS21%20-%20Heap%20push%20algorithm/1_50shhk44, https://media.saxion.nl/media/CDS21%20-%20Heap%20pop%20algorithm/1_x6g5ybot, https://media.saxion.nl/media/CDS21%20-%20Heap%20build%20algorithm/1_mto7jpzx<br>

### Artificial Intelligence <br>
- AI was used in this project mainly for debugging purposes and finding solutions to problems I encountered while implementing the algorithms.
The question mainly was composed by the problematic method and the question from sort: "Why does not this return...."/"Why does this give an error..." or
"How to fix this so that i give this result:...".
- What I asked AI to give me is the formulas for the calculating the coordinates of the stations in the graphical representation of the railway network.
Question was: "how to calculate where such coordinates would end up on this image drawn by SaxionApp: public record Coordinate(String label, double latitude, double longitude) {"
- I also asked for it to help me make the equals(Tuple tuple) method in the Tuple class, again because of debugging problems.
Question was: "how to make the equals method so that it works for both the key and the value in this tuple:" and I provided the code of the Tuple class.
- Another question was about the way I can implement the Manhattan distance formula in the A* algorithm in the SaxGraph class.
Question was: "how to make the manhattan distance formula with this estimator" and I provided the code of the estimator method in the SaxGraph class.
- The quicksort went though multiple fixes with the help of AI for it to work correctly in all cases.
- The SaxHeap's put method was also changed a lot of times with the help of AI, as it was not working correctly in the main Application



### 3. Complexity evaluation

* ### Dijsktra's Algorithm - O(|E| + |V| log V)<br>
|E| is the number of Edges (the roads or connections) in the graph -Dijkstra's has to look at every single edge in the entire graph exactly once.
When it picks a city to visit, it looks at all the roads leading out of it. This take O(|E|) time in total.
|V| is the number of Vertices (the nodes or cities) in the graph. Dijkstra's method keeps track of the best-known distance to every city you haven't fully visited yet.
The time spent managing and sorting the cities is O(|V| \log |V|) because the heap keeps things sorted and every time you move an item, you only have to compare it with its two "parents" or "children".
At the end the time results in the sum of the time to look at all the roads and the time spent managing the cities, which is O(|E| + |V| log |V|).<br>
* ### Minimum Cost Spanning Tree (Prim's Algorithm) - O(|E| log |V|)<br>
O(|V| \log |V|) is the time spent on the cities/houses (|V|) themselves. Like Dijkstra's, pulling out the minimum from a heap of size up to |V| takes O(\log |V|) time.
Since you do this for all |V| houses, the total time for this step is O(|V| \log |V|). Since you check every single cable in the graph, and each update takes O(\log |V|)
time on the heap, the total time for this step is O(|E| \log |V|). The overall time is the sum of these two steps, which is O(|E| \log |V|) since of edges |E|
is always at least the number of vertices |V| minus one and swallows the |V|.<br>
* ### Depth-First Search - O(|V| + |E|)<br>
The time it  takes to pass every road equals to O(|E|) and the time it takes to visit every city equals to O(|V|).
So the overall time to do both is O(|V| + |E|).<br>
* ### Quicksort (SaxArrayList) - O(n log n)<br>
The number of items to be sorted is n. The list is divided in half log n times until each sub-list contains only one item.
At each level of division, all n items need to be compared and rearranged, resulting in O(n) time per level.
By multiplying the number of items in the SaxArrayList (n) with the number of levels (log n), we get the overall time complexity of O(n log n).<br>
* ### Get Index Of Element/Linear search (SaxArrayList) - O(n)<br>
In this case the linear search depends fully on the size of the SaxArrayList, since it requires 
checking every single one of the n elements to either find it or confirm it's missing.
* ### Get Index Of Element/Binary search (SaxArrayList) - O(log n)<br>
The algorithm divides the SaxArrayList in half with each comparison, and with this reducing the search space by half each time.
This halving continues until the element is found or the search space is empty. The number of times you can halve n until you reach 1 is log n, 
so the time complexity is O(log n).<br>

### 4. What was difficult?

While developing the application, the most difficult part was correctly implementing the SaxGraph class and its algorithms.
The algorithms were challenging to understand first and second to turn them into code that works in any case. 
The two methods which are finding the shortest path between two nodes (Dijkstra's and A* algorithms) were the most difficult ones,
due to the many things that should be considered. Hard part was choosing the right data structures to use in order to make the algorithms and
later finding out that the classes which were used, had some bugs inside them, which needed to be fixed first.
I think that the structure of my code could be inproved, as some methods are way too long, sometimes i reuse code
in multiple places instead of making a separate method for it.
I also found it difficult to implement the AVL binary tree on time, even though I understand how it works,
and thinks I would be able to do it if I had more time.
I also think I am capable of doing better on my own without using many of the resources mentioned above, if not pressured by time.
I understand how the algorithms I had to take from somewhere else work and I think they are not impossible to think of, but
the time constraint made it hard to come up with them on my own.

### 5. Developer note

Dear diary,<br>
I report that I, Danaila Yoveva, student number 562606, have completed the railway track manager application as per the assignment requirements, 
even though I did not implement all the requirements due to time pressure. I really enjoyed this project because it is combination 
of new knowledge we acquired this school year and what we have previously talked about last year. It was difficult in a fun way,
but sometimes combined with other projects and deadlines it got stressful. In such moments I could not gather my thoughts properly and think
of the solutions completely on my own. Sometimes I just filled in what I thought was correct and if not, I used AI for
debugging it and finding the right solution.
I learned a lot about how the actual Java utils work from inside and I think that will help me in the future. I also never
before encountered graphs and their algorithms, so that is why with them, it was the most difficult. The last day of the project
I really struggled to make things work in the railway application. I regret not having time for the AVL tree implementation and to 
add tests for SaxStack and SaxQueue(even though it was not mentioned anywhere as needed and there were no test class for it, but for other classes there was), 
but I am happy with what I managed to do. For the test I ran into a problem very late in my development that when I was adding new tests
about stack and queue it was throwing OutOFMemoryError and I did not know how to fix it, nor did I have time to do.
The rest of the tests according to me work pretty well, even though the
coverage for the SaxGraph is not that high, but I tried to cover as much as possible.
The only not fun part about this project is the fact that it takes time whose majority was spent working on other two
projects also at the same time and stressing about their deadlines too. It was probably the most enjoyable one of the three.
I think the railway application idea is cool, but I would not certainly choose voluntarily to work on it for only one 
quartile time. However, I did not like it that much to work on it in the second quartile also.
I hope my work is satisfactory and meets the requirements of the assignment. <br>
Sincerely,<br>
Danaila Yoveva<br>




