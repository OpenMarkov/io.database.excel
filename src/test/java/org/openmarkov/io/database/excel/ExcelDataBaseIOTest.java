/*
 * Copyright (c) CISIAD, UNED, Spain,  2018. Licensed under the GPLv3 licence
 * Unless required by applicable law or agreed to in writing,
 * this code is distributed on an "AS IS" basis,
 * WITHOUT WARRANTIES OF ANY KIND.
 */

package org.openmarkov.io.database.excel;

import org.junit.Before;
import org.junit.Test;
import org.openmarkov.core.io.database.CaseDatabase;
import org.openmarkov.core.model.network.State;
import org.openmarkov.core.model.network.Variable;

import java.io.IOException;
import java.net.URL;
import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ExcelDataBaseIOTest {

    @Before public void setUp() throws Exception {
    }

    @Test public void testReadAndWrite() throws IOException {
        String filename = "/home/iago/Chocolatier scores.xls"; // TODO Generalize save route

        // Variables
        List<Variable> variables = new ArrayList<>();
        State[] scores = new State[11];
        for (int i = 0; i < 11; i++) {
            scores[i] = new State(Integer.toString(i));
        }
        Variable white = new Variable("White chocolate");
        white.setStates(scores);
        variables.add(white);
        Variable black = new Variable("Black chocolate");
        black.setStates(scores);
        variables.add(black);
        Variable freestyle = new Variable("Freestyle");
        freestyle.setStates(scores);
        variables.add(freestyle);

        // Cases of the database
        int nCases = 100;
        int[][] cases = new int[nCases][variables.size()];

        for (int variable = 0; variable < variables.size(); variable++) {
            for (int nCase = 0; nCase < nCases; nCase++) {
                cases[nCase][variable] = (int) (Math.random()*11);
            }
        }

        // CaseDatabase object
        CaseDatabase data = new CaseDatabase(variables,cases);
        ExcelDataBaseIO excelParser = new ExcelDataBaseIO();
        excelParser.save(filename, data);

        System.out.println("Writing ended");

        CaseDatabase result = excelParser.load(filename);
        excelParser.save(filename + "2", result);

        CaseDatabase result2 = excelParser.load(filename);
        excelParser.save(filename + "3", result2);

    }


    public static void matrixPrettyPrint(int[][] matrix) {
        int rows, columns; // size of the matrix in column and rows
        rows = matrix.length;
        columns = matrix[0].length;

        System.out.println();
        for (int row = 0; row < rows; row++) {
            System.out.print("  |");
            for (int column = 0; column < columns; column++) {
                // print each element formated to create pretty columns
                if (column == 0) {
                    System.out.printf("%4d", matrix[row][column]);
                } else {
                    System.out.printf("%5d", matrix[row][column]);
                }
            }
            System.out.println("  |"); // pretty matrix bounds
        }
        System.out.println();
    } // end matrixPrettyPrint



}