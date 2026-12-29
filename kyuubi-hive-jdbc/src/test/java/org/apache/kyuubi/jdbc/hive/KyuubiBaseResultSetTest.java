/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.kyuubi.jdbc.hive;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class KyuubiBaseResultSetTest {

  @Test
  public void testIsNonZeroForBIGINTValues() {
    assertFalse(KyuubiBaseResultSet.isNonZero(0L));
    assertTrue(KyuubiBaseResultSet.isNonZero(4294967296L));
    assertTrue(KyuubiBaseResultSet.isNonZero(-4294967296L));
    assertTrue(KyuubiBaseResultSet.isNonZero(8589934592L));
    assertTrue(KyuubiBaseResultSet.isNonZero(Long.MIN_VALUE));
    assertTrue(KyuubiBaseResultSet.isNonZero(Long.MAX_VALUE));
    assertTrue(KyuubiBaseResultSet.isNonZero(4294967295L));
    assertTrue(KyuubiBaseResultSet.isNonZero(4294967297L));
  }

  @Test
  public void testArrowResultSetGetBooleanForBIGINTValues() throws Exception {
    long[] values = {0L, 1L, 4294967296L, -4294967296L, 8589934592L, Long.MIN_VALUE};
    boolean[] expected = {false, true, true, true, true, true};

    for (int i = 0; i < values.length; i++) {
      final long value = values[i];
      KyuubiArrowBasedResultSet resultSet =
          new KyuubiArrowBasedResultSet() {
            @Override
            public Object getObject(int columnIndex) {
              return value;
            }

            @Override
            public boolean next() {
              return false;
            }
          };
      assertEquals(expected[i], resultSet.getBoolean(1), "value " + value);
    }
  }
}
