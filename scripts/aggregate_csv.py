#!/usr/bin/env python3
import csv
import sys
from collections import defaultdict
from pathlib import Path


def load_records(csv_path: Path) -> list[dict[str, str]]:
    with csv_path.open("r", encoding="utf-8-sig", newline="") as file:
        return list(csv.DictReader(file))


def aggregate_by_book(records: list[dict[str, str]]) -> dict[str, int]:
    result: dict[str, int] = defaultdict(int)
    for record in records:
        result[record["book_title"]] += int(record["study_minutes"])
    return dict(sorted(result.items(), key=lambda item: (-item[1], item[0])))


def aggregate_by_month(records: list[dict[str, str]]) -> dict[str, int]:
    result: dict[str, int] = defaultdict(int)
    for record in records:
        month = record["study_date"][:7]
        result[month] += int(record["study_minutes"])
    return dict(sorted(result.items()))


def main() -> int:
    if len(sys.argv) != 2:
        print("Usage: python aggregate_csv.py <study_records.csv>")
        return 1

    csv_path = Path(sys.argv[1])
    if not csv_path.exists():
        print(f"File not found: {csv_path}")
        return 1

    records = load_records(csv_path)
    if not records:
        print("No records found.")
        return 0

    print("[Aggregate By Book]")
    for book_title, total_minutes in aggregate_by_book(records).items():
        print(f"{book_title}: {total_minutes} minutes")

    print("\n[Aggregate By Month]")
    for month, total_minutes in aggregate_by_month(records).items():
        print(f"{month}: {total_minutes} minutes")

    return 0


if __name__ == "__main__":
    raise SystemExit(main())
