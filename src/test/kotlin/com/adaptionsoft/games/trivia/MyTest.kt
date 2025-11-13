package com.adaptionsoft.games.trivia

import io.kotest.core.spec.style.WordSpec
import io.kotest.matchers.shouldBe

class MyTest: WordSpec(
    {

        beforeTest {
            println("Starting a test...")
        }
        "A simple test" should {
            "verify that true is true" {
                true shouldBe true
            }
        }
    }
)
