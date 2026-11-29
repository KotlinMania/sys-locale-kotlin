# Immediate Actions - High-Value Files

Based on AST analysis, here are the concrete next steps.

## Summary

- **Files Present:** 6/7 (85.7%)
- **Function parity:** 13/17 matched (target 26) — 76.5%
- **Class/type parity:** 14/15 matched (target 16) — 93.3%
- **Combined symbol parity:** 27/32 matched (target 42) — 84.4%
- **Average inline-code cosine:** 0.28 (function body across 6 matched files)
- **Average documentation cosine:** 0.25 (doc text across 6 matched files)
- **Cheat-zeroed Files:** 0
- **Critical Issues:** 5 files with <0.60 function similarity
- **Needs Review:** 0 files with 0.60-0.84 function similarity
- **Excellent:** 1 files with >=0.85 function similarity

## Priority 1: Fix Incomplete High-Dependency Files

No incomplete high-dependency files detected.

## Priority 2: Port Missing High-Value Files

Critical missing files (>10 dependencies):

No missing high-value files detected.

## Detailed Work Items

Every matched file is listed below with function and type symbol parity.

### 1. unix

- **Target:** `unix.Unix`
- **Similarity:** 0.12
- **Dependents:** 0
- **Priority Score:** 51108.8
- **Functions:** 4/8 matched (target 4)
- **Missing functions:** `get`, `parse_identifier`, `env_get`, `case`
- **Types:** 2/3 matched (target 2)
- **Missing types:** `MockEnv`
- **Tests:** 0/4 matched

### 2. apple

- **Target:** `apple.Apple`
- **Similarity:** 0.27
- **Dependents:** 0
- **Priority Score:** 1207.3
- **Functions:** 3/3 matched (target 15)
- **Missing functions:** _none_
- **Types:** 9/9 matched
- **Missing types:** _none_

### 3. wasm

- **Target:** `wasm.Wasm`
- **Similarity:** 0.08
- **Dependents:** 0
- **Priority Score:** 309.2
- **Functions:** 2/2 matched
- **Missing functions:** _none_
- **Types:** 1/1 matched (target 3)
- **Missing types:** _none_

### 4. android

- **Target:** `android.Android`
- **Similarity:** 0.15
- **Dependents:** 0
- **Priority Score:** 308.5
- **Functions:** 3/3 matched
- **Missing functions:** _none_
- **Types:** 0/0 matched
- **Missing types:** _none_

### 5. windows_sys

- **Target:** `windowssys.WindowsSys`
- **Similarity:** 1.00
- **Dependents:** 0
- **Priority Score:** 200.0
- **Functions:** 0/0 matched
- **Missing functions:** _none_
- **Types:** 2/2 matched
- **Missing types:** _none_

### 6. windows

- **Target:** `windows.Windows`
- **Similarity:** 0.07
- **Dependents:** 0
- **Priority Score:** 109.3
- **Functions:** 1/1 matched (target 2)
- **Missing functions:** _none_
- **Types:** 0/0 matched
- **Missing types:** _none_

## Success Criteria

For each file to be considered "complete":
- **Similarity ≥ 0.85** (Excellent threshold)
- All public APIs ported
- All tests ported
- Documentation ported
- port-lint header present

## Reexport / Wiring Modules

These files match `reexport_modules` patterns in `.ast_distance_config.json`. They are filtered out of
normal priority and missing-file ladders because they are wiring
modules, not direct logic ports. Consult them for call-site routing;
do not treat them as the next implementation target by default.

### Missing

| Source | Expected target | Deps | Source path | Expected path |
|--------|-----------------|------|-------------|---------------|
| `lib` | `Lib` | 0 | `lib.rs` | `Lib.kt` |

