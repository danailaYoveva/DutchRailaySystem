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
* Structure
* Implementation
* Source Reference

### 3. Complexity evaluation
### 4. What was difficult?
### 5. Developer notes

