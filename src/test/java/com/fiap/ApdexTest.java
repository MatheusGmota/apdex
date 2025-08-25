// RM 557254
// Matheus Gregorio Mota
package com.fiap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApdexTest {

        private Apdex apdex;

        @BeforeEach
        public void arrange() {
            this.apdex = new Apdex();
        }

        @Test
        public void apdexBom() {
            //Arrange
            //Apdex apdex = new Apdex();

            //Act
            float apdexBom = apdex.calcularApdex(557254,0,557254);

            //Assert
            assertEquals(1, apdexBom, 0);
        }

        @Test
        public void apdexRazoavel() {
            //Act
            float apdexBom = apdex.calcularApdex(390077,52,557254);

            //Assert
            assertEquals(0.70, apdexBom, 0.1);
        }

        @Test
        public void apdexRuim() {
            float apdexBom = apdex.calcularApdex(306489,2,557254);

            //Assert
            assertEquals(0.55, apdexBom, 0.05);
        }

        @Test
        public void apdexInaceitavel() {
            float apdexBom = apdex.calcularApdex(273054,612,557254);

            //Assert
            assertEquals(0.49, apdexBom, 0.05);
        }
    }
