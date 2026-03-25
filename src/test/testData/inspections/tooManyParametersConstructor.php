<?php
class UnderConstructorThreshold {
    // Constructor threshold: 4 — 4 params at threshold, no warning
    public function __construct($a, $b, $c, $d)
    {
    }
}

class OverConstructorThreshold {
    // Constructor threshold: 4 — 5 params should trigger
    public function <warning descr="Function has 5 parameters (threshold: 4)">__construct</warning>($a, $b, $c, $d, $e)
    {
    }
}

class RegularMethodStillUsesLowerThreshold {
    // Regular method threshold: 3 — 4 params should trigger
    public function <warning descr="Function has 4 parameters (threshold: 3)">regularMethod</warning>($a, $b, $c, $d): void
    {
    }
}
