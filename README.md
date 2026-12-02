# Java shift payroll

## Shift Payroll Console Exercise

Java coursework that collects employee information and prints a payroll report from an in-memory two-dimensional array.

## Educational provenance and attribution

This README documents the existing coursework in the sanalif repository `105223004_Ikhsan_THT3_PBO`. The original repository identifier preserves the Ikhsan / 105223004 assignment context; it is not a new authorship claim. Existing source comments, educational examples, and any original attributions remain the author’s work. Exact institutional or sole-author attribution has not been independently verified. The original assignment identifier is retained for provenance; no license grant is made by this documentation.

No existing README was present in the collected snapshot.

## Files and behavior

- `Main.java`: The Main entry point collects ID, name, shift, weekly hours, and absence days. It selects shift-based hourly rates, applies overtime and short-hours rules, subtracts absence deductions, and prints a console table.

## Installation and run status

No installation or run procedure has been verified for this snapshot. Executable setup commands are intentionally withheld from this draft. Review the requirements and known limitations first; an isolated build or preview is needed before publishing a tested procedure.

## Known limitations

Invalid hours above the allowed range and absence days above the allowed range are marked in the display but still reach payroll calculations. Numeric parsing and employee count need validation. The overtime formula pays the base rate for all hours and then adds a 1.5-rate amount for overtime hours, effectively paying 2.5 times the rate for those hours; confirm the assignment policy before changing it. Nonpositive totals become a dash. Currency uses double and default-locale formatting. No persistence or tests were found; do not use this as a verified payroll system.

## Audit scope

Static inspection of the downloaded default branch (`main`) only. Other branches and Git history were not scanned. Source was not compiled or executed, dependencies were not installed, and no runtime results are claimed. This README is a local draft for review; the original repository and source files were not modified.
## Repository identity

Current repository: `sanalif/java-shift-payroll`. Original repository identifier: `105223004_Ikhsan_THT3_PBO`. The original coursework context and contribution history are retained.
