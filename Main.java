import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("1 Unique Integers");
        // 1
        int[] numbers = {1, 2, 3, 4, 4, 5};
        HashSet<Integer> set1 = new HashSet<>();
        for (int num : numbers) {
            set1.add(num);
        }
        System.out.println("Unique numbers: " + set1);

        System.out.println("\n2 Check Membership");
        // 2
        HashSet<String> allowedUsers = new HashSet<>();
        allowedUsers.add("alice");
        allowedUsers.add("bob");
        allowedUsers.add("charlie");
        System.out.println("Is 'alice' valid? " + isValid(allowedUsers, "alice"));
        System.out.println("Is 'david' valid? " + isValid(allowedUsers, "david"));

        System.out.println("\n3 Set Size & Emptiness");
        // 3
        HashSet<Integer> set3 = new HashSet<>();
        set3.add(10);
        set3.add(20);
        set3.add(30);
        System.out.println("Size: " + set3.size());
        set3.clear();
        System.out.println("Is empty after clear? " + set3.isEmpty());

        System.out.println("\n4 Remove Elements");
        // 4
        HashSet<String> names = new HashSet<>();
        names.add("Anna");
        names.add("Bob");
        names.add("Charlie");
        names.add("Diana");
        names.add("Eve");
        System.out.println("Original: " + names);
        boolean removed = names.remove("Bob");
        System.out.println("Removed Bob? " + removed);
        System.out.println("After removal: " + names);

        System.out.println("\n5 Bulk Add (addAll)");
        // 5
        HashSet<Integer> setA = new HashSet<>();
        setA.add(1);
        setA.add(2);
        setA.add(3);

        HashSet<Integer> setB = new HashSet<>();
        setB.add(3);
        setB.add(4);
        setB.add(5);

        setA.addAll(setB);
        System.out.println("After addAll: " + setA);

        System.out.println("\n6 Bulk Remove (removeAll)");
        // 6
        HashSet<Integer> setA6 = new HashSet<>();
        setA6.add(1);
        setA6.add(2);
        setA6.add(3);
        setA6.add(4);
        setA6.add(5);

        HashSet<Integer> setB6 = new HashSet<>();
        setB6.add(3);
        setB6.add(4);
        setB6.add(6);

        setA6.removeAll(setB6);
        System.out.println("After removeAll: " + setA6);

        System.out.println("\n7 Retain Common (retainAll)");
        // 7
        HashSet<String> setX = new HashSet<>();
        setX.add("apple");
        setX.add("banana");
        setX.add("orange");
        setX.add("grape");

        HashSet<String> setY = new HashSet<>();
        setY.add("banana");
        setY.add("grape");
        setY.add("kiwi");

        setX.retainAll(setY);
        System.out.println("After retainAll: " + setX);

        System.out.println("\n8 Contains All (containsAll)");
        // 8
        HashSet<Integer> setA8 = new HashSet<>();
        setA8.add(1);
        setA8.add(2);
        setA8.add(3);
        setA8.add(4);

        HashSet<Integer> setB8 = new HashSet<>();
        setB8.add(2);
        setB8.add(3);

        if (setA8.containsAll(setB8)) {
            System.out.println("setA contains all elements of setB!");
        } else {
            System.out.println("setA does NOT contain all elements of setB");
        }

        System.out.println("\n9 Deduplicate Words");
        // 9
        String sentence = "hello world java world programming java";
        String[] words = sentence.split(" ");
        HashSet<String> uniqueWords = new HashSet<>();
        for (String word : words) {
            uniqueWords.add(word);
        }
        System.out.println("Unique words: " + uniqueWords);

        System.out.println("\n10 Case-Insensitive Unique Words");
        // 10
        String[] mixedWords = {"Apple", "apple", "APPLE", "Banana", "banana"};
        HashSet<String> caseInsensitiveSet = new HashSet<>();
        for (String word : mixedWords) {
            caseInsensitiveSet.add(word.toLowerCase());
        }
        System.out.println("Case-insensitive unique: " + caseInsensitiveSet);

        System.out.println("\n11 Basic Offer/Peek/Poll");
        // 11
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);
        System.out.println("Peek: " + queue.peek());
        System.out.println("Polling all:");
        while (!queue.isEmpty()) {
            System.out.println("Polled: " + queue.poll());
        }

        System.out.println("\n12 Stack Behavior");
        // 12
        ArrayDeque<String> stack = new ArrayDeque<>();
        stack.push("First");
        stack.push("Second");
        stack.push("Third");
        System.out.println("Popping all:");
        while (!stack.isEmpty()) {
            System.out.println("Popped: " + stack.pop());
        }

        System.out.println("\n13 Add First/Last");
        // 13
        ArrayDeque<Integer> deque13 = new ArrayDeque<>();
        deque13.addFirst(10);
        deque13.addLast(20);
        deque13.addFirst(5);
        deque13.addLast(25);
        System.out.println("Deque order:");
        for (Integer num : deque13) {
            System.out.println(num);
        }

        System.out.println("\n14 Offer First/Last Return Value");
        // 14
        ArrayDeque<String> deque14 = new ArrayDeque<>();
        System.out.println("OfferFirst 'a': " + deque14.offerFirst("a"));
        System.out.println("OfferLast 'b': " + deque14.offerLast("b"));
        System.out.println("OfferFirst 'c': " + deque14.offerFirst("c"));
        System.out.println("Deque: " + deque14);

        System.out.println("\n15 Peek Variants");
        // 15
        ArrayDeque<String> deque15 = new ArrayDeque<>();
        deque15.add("one");
        deque15.add("two");
        deque15.add("three");
        System.out.println("peek(): " + deque15.peek());
        System.out.println("peekFirst(): " + deque15.peekFirst());
        System.out.println("peekLast(): " + deque15.peekLast());

        ArrayDeque<String> emptyDeque = new ArrayDeque<>();
        System.out.println("peek() on empty: " + emptyDeque.peek());

        System.out.println("\n16 Poll Variants");
        // 16
        ArrayDeque<String> deque16 = new ArrayDeque<>();
        deque16.add("A");
        deque16.add("B");
        deque16.add("C");
        deque16.add("D");

        System.out.println("Poll sequence:");
        System.out.println("poll(): " + deque16.poll());
        System.out.println("pollFirst(): " + deque16.pollFirst());
        System.out.println("pollLast(): " + deque16.pollLast());
        System.out.println("poll(): " + deque16.poll());
        System.out.println("poll() on empty: " + deque16.poll());

        System.out.println("\n17 Remove First/Last Occurrence");
        // 17
        ArrayDeque<String> deque17 = new ArrayDeque<>();
        deque17.add("a");
        deque17.add("b");
        deque17.add("c");
        deque17.add("b");
        deque17.add("a");
        System.out.println("Original: " + deque17);

        deque17.removeFirstOccurrence("b");
        System.out.println("After removeFirstOccurrence('b'): " + deque17);

        deque17.removeLastOccurrence("a");
        System.out.println("After removeLastOccurrence('a'): " + deque17);

        System.out.println("\n18 IsEmpty & Size");
        // 18
        ArrayDeque<String> deque18 = new ArrayDeque<>();
        System.out.println("Empty deque - size: " + deque18.size() + ", isEmpty: " + deque18.isEmpty());

        deque18.add("item1");
        System.out.println("After add - size: " + deque18.size() + ", isEmpty: " + deque18.isEmpty());
        deque18.remove();
        System.out.println("After remove - size: " + deque18.size() + ", isEmpty: " + deque18.isEmpty());

        System.out.println("\n19 Clear Deque");
        // 19
        ArrayDeque<String> deque19 = new ArrayDeque<>();
        deque19.add("x");
        deque19.add("y");
        deque19.add("z");
        System.out.println("Before clear: " + deque19);

        deque19.clear();
        System.out.println("After clear - peek(): " + deque19.peek());
        System.out.println("After clear - isEmpty: " + deque19.isEmpty());

        System.out.println("\n20 Palindrome Check (Deque)");
        // 20
        String test1 = "racecar";
        String test2 = "hello";
        System.out.println(test1 + " is palindrome? " + isPalindrome(test1));
        System.out.println(test2 + " is palindrome? " + isPalindrome(test2));

        System.out.println("\n21 Task Scheduler System");
        // 21
        TaskScheduler scheduler = new TaskScheduler();
        scheduler.addTask("Normal Task 1", false);
        scheduler.addTask("High Priority Task 1", true);
        scheduler.addTask("Normal Task 2", false);
        scheduler.addTask("High Priority Task 2", true);

        System.out.println("Processing tasks:");
        System.out.println(scheduler.processTask());
        System.out.println(scheduler.processTask());
        System.out.println(scheduler.processTask());
        System.out.println(scheduler.processTask());
        System.out.println(scheduler.processTask()); // Should show empty message
    }

    // Method for task 2
    public static boolean isValid(HashSet<String> allowedUsers, String name) {
        return allowedUsers.contains(name);
    }

    // Method for task 20
    public static boolean isPalindrome(String str) {
        ArrayDeque<Character> deque = new ArrayDeque<>();

        // Add all characters to deque
        for (char c : str.toCharArray()) {
            deque.add(c);
        }

        // Compare from both ends
        while (deque.size() > 1) {
            if (deque.pollFirst() != deque.pollLast()) {
                return false;
            }
        }
        return true;
    }

    // Inner class for task 21
    static class TaskScheduler {
        private ArrayDeque<String> taskQueue = new ArrayDeque<>();

        public void addTask(String task, boolean highPriority) {
            if (highPriority) {
                taskQueue.addFirst(task);
                System.out.println("Added high priority: " + task);
            } else {
                taskQueue.addLast(task);
                System.out.println("Added normal: " + task);
            }
        }

        public String processTask() {
            if (taskQueue.isEmpty()) {
                return "No tasks to process";
            }
            return "Processing: " + taskQueue.pollFirst();
        }
    }
}