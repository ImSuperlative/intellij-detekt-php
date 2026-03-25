<?php
// With ignorePrivate=true and threshold=2, private methods don't count
class <warning descr="Class has 3 methods (threshold: 2)">TooManyPublic</warning>
{
    public function one(): void {}
    public function two(): void {}
    public function three(): void {}
    private function hidden(): void {}
}

class NotTooMany
{
    public function one(): void {}
    private function two(): void {}
    private function three(): void {}
    private function four(): void {}
}
