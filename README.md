# Project report template

Copy this file into your project repository as `docs/PROJECT_REPORT.md` and replace the prompts.

## 1. Project identity

- Project title: Bank Managemnet System 
- Team members: Katelyn Gezalian and Margaret Oh
- Repository URL: https://github.com/boxytigers/2400_Final_Project.git
- Selected difficulty: Medium
- Date: 12/10/2026

## 2. Problem and users
_What problem does the application solve? Who uses it? What is explicitly out of scope?_
Users want to use a bank to create their account, and to do transactions on their money
People who want to use the bank and store their money use it

explicit out of scope:
    Using real data

## 3. Requirements
_List functional requirements, input constraints, output requirements, and at least three assumptions._
functional requirements:
    - Hashmap of User string and transaction value
    - Create & save Account
    - Deposit, withdraw, & Transfer funds
    - Reject impossible requests
    - Maintain a record of transactions
    - Display summaries/reports
    - Process transactions with queue in a batch & report outcomes

input constraints:
    real user information

output requirements:
    Display Summary 
    Inform transaction success status (succes/fail)

Assumptions for Implementation:
    1. Multiple hashmaps and objects
    2. Navigation back to main menu (options)
    3. Create more methods than what was outlined in the specifications 


## 4. Design
_Include a small architecture or data-model diagram. Explain the role of every central data structure and the invariant it maintains._

![alt text](image.png)
    (Hover over image.png and the diagram will appear)

## 5. Core algorithm
_Provide pseudocode or a step-by-step explanation. Explain why this algorithm is appropriate and identify one alternative you considered._
    pseudocode: protected static Map<String, ArrayList<transaction>> bank = new HashMap<>(); //(key, list)
    
    Implementing the Hashmap containing an adjacency list because it is the best system for record keeping and maintianing a relationship
    between users and their data.
        - Allows reference and storage
        - Minimizes complexity
        - Stores everything neatly and in one place

    An alternative we considered was using a linked list within the Hashmap instead of an adjacency list


## 6. Complexity
_Define the input-size variables. Give time and auxiliary-space complexity for every required operation. If you benchmarked, include the fixture sizes, environment, measurement method, and results._

Operation 1: Create new User
Time: O(1)
Space: O(n)
Reason: Add into hashmap, Stores n users
Evidence: String person = userName + userId;

Operation 2: Process User Action input (Queue)
Time: O(n)
Space: O(n)
Reason: Processes in batch through queue
Evidence: Because Queues are Fifo, they take O(n) time and space.

Operation 3: Adjacency List (core algorithm)
Time: O(deg(V))
Space: O(V+E)
Reason: Used to connect accounts with transaction history
Evidence: Time and Space complexity are reliant on vertices and edges

Operation 4: HashMap (Persistency)
Time: O(1)
Space: O(n)
Reason: Keys are unique so no overlapping bucket
Evidence: Time and Space are related to hashmap

## 7. Testing
_Summarize normal, boundary, invalid-input, and integration tests. Include the command used to run them and the final result._
    **Demo: Unsuccessful Versus Successful Transfer**
    Inputs: 
    1
    LeonKennedy
    600
    3
    LeonKennedy1
    400
    1
    6
    1
    Chris Redfield
    400
    1
    3
    LeonKennedy1
    100
    1
    5
    5
    1
    1
    **Demo: Withdrawls and Deposit**
    2 successful withdrawls and one deposit. 1 unsuccessful withdrawl
    Inputs:
    1
    Steve Rogers
    200
    1
    10
    1
    1
    20
    1
    2
    10
    1
    1
    500
    1
    5
    5
    1

# Output Summary: for Unsuccessful Versus Successful Transfer #
=== Chris Redfield's Personal Inquiry ===
UserId: 2

Current Balance: $400

*** Transaction History ***
created hashmap is: {Chris Redfield2=[transaction@5e2de80c, transaction@1d44bcfa], LeonKennedy1=[transaction@266474c2]}
the transaction is: transaction@6f94fa3e
Chris Redfield2:transaction@5e2de80c
User: Chris Redfield2
Action: null
TransactionID: 1
Amount Modified: $400
New Balance: $400
Recieving Account: LeonKennedy1

Chris Redfield2:transaction@1d44bcfa
User: Chris Redfield2
Action: transfer
TransactionID: 2
Amount Modified: $100
New Balance: $300
Recieving Account: LeonKennedy1
------------------------------------------------------------
# Output Summary: Withdrawls and Deposit #
=== Steve Rogers's Personal Inquiry ===
UserId: 1

Current Balance: $170

*** Transaction History ***
created hashmap is: {Steve Rogers1=[transaction@266474c2, transaction@6f94fa3e, transaction@5e481248, transaction@66d3c617]}
the transaction is: transaction@63947c6b
Steve Rogers1:transaction@266474c2
User: Steve Rogers1
Action: null
TransactionID: 0
Amount Modified: $0
New Balance: $200
Recieving Account: 

Steve Rogers1:transaction@6f94fa3e
User: Steve Rogers1
Action: withdrawal
TransactionID: 1
Amount Modified: $10
New Balance: $190
Recieving Account: 

Steve Rogers1:transaction@5e481248
User: Steve Rogers1
Action: withdrawal
TransactionID: 2
Amount Modified: $20
New Balance: $170
Recieving Account: 

Steve Rogers1:transaction@66d3c617
User: Steve Rogers1
Action: deposit
TransactionID: 3
Amount Modified: $10
New Balance: $180
Recieving Account: 

## 8. Demonstration
_Link to the demo video. Explain the workflow shown._


## 9. Limitations and future work
_Describe known limitations, data-quality concerns, security or privacy concerns, and two realistic extensions._
limitations and out of scope:
    Fully developed UI
        - Unfamiliar with GUI
        - Time constraints
    Greater security measures (No Hack Warning)
        - Program doesn’t take real emails or social securities
    Requesting money
        - There is no user to reach out to in order to approve
    Generation of random sequence of #’s for UserId
        - Too large for the project

## 10. Contributions and tool disclosure
_Describe each team member’s contribution. Disclose any generative-AI assistance, external code, datasets, libraries, or tutorials used, including links and what was independently verified._
Katelyn:
    Katelyn was responsible for creating the user.java (methods) and userMenu.java (main) classed.
    userMenu hosts the main which is responsible for running and compiling all the different classes/methods
    user has all the methods for executing based on user input and adding fucntions to the queue

Margaret: 
    Margaret was responsible for implementing the fundChange.java class
    these methods handle different types of transactions linked to the account

Together:
    - Debugging
    - transaction.java 
    - brainstorming


Sources:
    - https://www.w3schools.com/java/java_hashmap.asp 
    - https://www.geeksforgeeks.org/java/hashmap-get-method-in-java/ 
    - https://www.geeksforgeeks.org/java/hashmap-put-method-in-java/ 
    - https://stackoverflow.com/questions/26892772/how-to-access-non-static-variables-methods-from-a-different-class?__cf_chl_rt_tk=CgQ9TMCNa-CEcLojm3qz3FPxB_7OJZM_5Mym0IYktamIvhsKe8EU5Mlxh6uGH2Wg3CY5PPQ1qeUJIiKQ7LxDxLTczSZQClud7kG_WO77uYL-TOnltQLVUEz0FJRHzit21KB_Gwp8GImgco4BuOS8mjXwecqjN8SW 


*generative AI was used as a research tool in order better understand the assignments requirements.
It was occasionally used for debugging questions, but all debugging was done manually*
