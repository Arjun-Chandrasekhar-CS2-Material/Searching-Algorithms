# Searching and sorting algorithms

Implement and test the two classic searching algorithms - linear search and binary search. That's it.

You will implement two separate versions of each searching algorithm - one that searches an `int[]` for a target and one that searches a `String[]`.

In this lab you will also practice using custom exceptions. Binary search requires the input array to be pre-sorted. Your binary search methods must check that the input array is pre-sorted before proceeding with the actual binary search. To facilitate this, the starter code includes a custom class called `ArrayNotSortedException.java`. This defines a custom exception that we can throw; if the code crashes with this particular exception, then we know exactly why the code crashed. If the input array is not sorted your method should throw an exception as follows:

```
throw new ArrayNotSortedException("Error: input array not sorted.");
```
Note that the error message inside the quotes can be anything you like; what matters is that the exception gets thrown if the method is given an unsorted array as input.

## Code to Write

Fill in all of the methods in `SearchAlgorithms.java` and add more tests to `SearchAlgorithmsTest.java`. 

## Unit Testing

To test the functionality of your code, type the following in the console and press enter:
```
gradle test
```

## Running Without Unit Testing

Sometimes a test won't pass, and you don't understand why. In these situations, it can be helpful to run the code without testing it.
Perhaps you want to add print statements to the code that output the values of variables for the sake of troubleshooting. There is a
`main` method inside of the class `CustomStringMain.java` that is empty. You can add any code here that you want. In order to compile and run that main method in the terminal, execute this command:
```
bash run.bash
```
This command still uses `gradle`, so you'll see a message about the build succeeding before seeing any output from your
code. Of course, this assumes your code has no syntax errors and successfully compiles. It cannot run if it cannot compile.

## Saving your work

Changes to files in a GitHub codespace are saved within that codespace automatically, but they are not saved to your repository automatically. You will only be able to see the changes in the codespace itself and not within the associated repository, but codespaces eventually get deleted after being inactive for too long. To save your work permanently, you need to commit and push your changes using command line `git` commands. This will present a bit of a technical hurdle, but hopefully you will become used to it in time.

```
git add *
git commit -m "Updated code"
git push
```

If these three commands do not all succeed, then your code is not in the repository yet. If any of these commands give errors indicating that the code cannot be added, committed, or pushed, then let me know so that I can help.
