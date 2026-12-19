"""Compile the examples and check their console output using only standard tools."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

# Main class, standard input, expected output
CASES = [('LinkedListDemo',
  '',
  'null\n30 -> null\n10 -> 20 -> 30 -> null\n30 -> 20 -> 10 -> null\n10 -> 20 -> 30 -> null')]

with TemporaryDirectory() as out:
    sources = sorted(str(p) for p in Path(__file__).parent.rglob("*.java"))
    run(["javac", "-d", out, *sources], check=True, timeout=60)
    run(["java", "-ea", "-cp", out, "BoundaryChecks"], check=True, timeout=8)
    for main, data, expected in CASES:
        result = run(["java", "-cp", out, main], input=data, text=True,
                     capture_output=True, timeout=8, check=True)
        lines = [line.rstrip() for line in result.stdout.splitlines()]
        actual = "\n".join(lines)
        if actual != expected:
            raise AssertionError(f"{main} input {data!r}: expected {expected!r}, got {actual!r}")
    print(f"Compiled {len(sources)} files. Passed {len(CASES)} console checks.")
