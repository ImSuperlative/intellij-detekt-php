<?php
// Threshold: 1 — 2 throw statements should trigger
function <warning descr="Function has 2 throw statements (max: 1)">tooManyThrows</warning>(array $data): void
{
    if (!isset($data['name'])) {
        throw new \InvalidArgumentException('Missing name');
    }
    if (!isset($data['email'])) {
        throw new \InvalidArgumentException('Missing email');
    }
}

class Validator {
    public function <warning descr="Function has 3 throw statements (max: 1)">validate</warning>($a, $b, $c): void
    {
        if (!$a) {
            throw new \RuntimeException('a');
        }
        if (!$b) {
            throw new \RuntimeException('b');
        }
        if (!$c) {
            throw new \RuntimeException('c');
        }
    }
}
