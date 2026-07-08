public class LeaderBoard {
    //not too hard if you know singly list and cocktail sort :)
     String userName;
     int userScore;

    public int getUserScore() {
        return userScore;
    }

    public void setUserScore(int userScore) {
        this.userScore = userScore;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    class Node {
    String name;
    int score;
    Node next;

    Node(String name, int score) {
        this.name = name;
        this.score = score;
        this.next = null;
    }
}
    public Node head;
    public int count;
    public final int MAX_SIZE = 10;

    public LeaderBoard() {
        head = null;
        count = 0;
    }

    public void addScore(String name, int score) {
        Node newNode = new Node(name, score);

        if (count < MAX_SIZE) {
            if (head == null) {
                head = newNode;
            } else {
                Node temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
            }
            count++;
            System.out.println("Added: " + name + " - " + score);
        } else {
            Node temp = head;
            int minScore = head.score;
            Node minNode = head;
            Node prevMin = null;
            Node prev = null;

            while (temp != null) {
                if (temp.score < minScore) {
                    minScore = temp.score;
                    minNode = temp;
                    prevMin = prev;
                }
                prev = temp;
                temp = temp.next;
            }

            if (score > minScore) {
                if (prevMin == null) {
                    head = head.next;
                } else {
                    prevMin.next = minNode.next;
                }

                temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
                System.out.println("Replaced lowest score. Added: " + name + " - " + score);
            } else {
                System.out.println("Score too low. Not added to leaderboard.");
            }
        }
    }

    public void cocktailSort() {
        if (head == null || head.next == null) return;

        boolean swapped = true;

        while (swapped) {
            swapped = false;

            Node curr = head;
            Node prev = null;

            while (curr != null && curr.next != null) {
                if (curr.score < curr.next.score) {
                    Node next = curr.next;
                    curr.next = next.next;
                    next.next = curr;

                    if (prev == null) {
                        head = next;
                    } else {
                        prev.next = next;
                    }
                    prev = next;
                    swapped = true;
                } else {
                    prev = curr;
                    curr = curr.next;
                }
            }

            if (!swapped) break;

            swapped = false;
            curr = head;
            prev = null;

            while (curr != null && curr.next != null) {
                if (curr.score < curr.next.score) {
                    Node next = curr.next;
                    curr.next = next.next;
                    next.next = curr;

                    if (prev == null) {
                        head = next;
                    } else {
                        prev.next = next;
                    }
                    prev = next;
                    swapped = true;
                } else {
                    prev = curr;
                    curr = curr.next;
                }
            }
        }
    }

    public void displayScores() {
        cocktailSort();

        if (head == null) {
            System.out.println("No scores available.");
            return;
        }

        System.out.println("\n=== LEADERBOARD ===");
        Node temp = head;
        int rank = 1;

        while (temp != null) {
            System.out.println(rank + ". " + temp.name + " - " + temp.score);
            temp = temp.next;
            rank++;
        }
        System.out.println("===================");
    }
}

