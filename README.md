# Singly linked list practice

A new, AI-assisted study exercise added to a previously empty repository. Follow one list through insertion, traversal and reversal.

## Trace the links

Run `java LinkedListDemo.java` from the repository root with JDK 21.

```text
null
30 -> null
10 -> 20 -> 30 -> null
30 -> 20 -> 10 -> null
10 -> 20 -> 30 -> null
```

The first two lines show that reversing an empty or single-node list leaves it unchanged. The last two lines show that reversing twice restores the original order.

## Why save the next node?

In [reverse()](LinkedListDemo.java), the first iteration saves the node containing 20 before pointing 10 back to null. Without that saved reference, the rest of the list would be unreachable from 10.

Prepending takes constant time. Reversal visits every node once and uses a fixed number of references. The display method builds a separate string.

Try prepending a second 20 before the first three-node reversal. Predict the new order before running it.

## Can two nodes hold the same number?

Yes. Prepending 10, then 20, then another 20 creates three distinct nodes. Reversal changes the direction of each link while keeping the values intact. The result is `10 -> 20 -> 20 -> null`. Adding 5 now puts it before 10, which also checks that the head moved correctly.

## Automated checks

Run `python3 check.py` with Python 3.9+ and JDK 21 on your PATH. The script compiles all Java sources in a temporary directory and runs [boundary checks](tests/BoundaryChecks.java) with assertions enabled and compares selected console runs with expected results. GitHub Actions runs the same checks on pushes and pull requests.
