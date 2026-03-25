<?php
// Threshold: 3 — 2 methods, no warning
class SmallClass {
    public function methodOne(): void {}
    public function methodTwo(): void {}
}

// Threshold: 3 — 3 methods, at threshold, no warning
class AtThreshold {
    public function methodOne(): void {}
    public function methodTwo(): void {}
    public function methodThree(): void {}
}
