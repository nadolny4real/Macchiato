# Macchiato - experimental Java mini bank

This project was made for educational purpouses, I intend to learn more about Java, POO and data base.

This project started with a terminal interface, and a sqlite for the database, the features of this mini banking system are primordially:
 
 - Create an account with a login and password and having some start money to work with
 - Change both username and password without affecting you bancary informations like balance, and transfer history
 - Possibility to make transfers between accounts and also reciving money from others
 - Transfer history for all the money you send or recived.

The project works around some main classes, here are each one of them and what they actually do:

 - The main class:
   Will connect all the functions in the entire program, in addition to recive the user inputs and do what the user requested.
 - The usuario class:
   This one controls the user info in a encapsulated system where you have getters and setters for almost all the informations in the database, with the sole exception of the user password, that only get a reciver with the password the user tried to put in login, and a comparative will return if those two passwords are equals or no.
 - ConnectionFactory class:
   Will set the path to the database and create a connection
 - The initializer class:
   Will actually initiate the database and executing the sql commands inside the migration folder
