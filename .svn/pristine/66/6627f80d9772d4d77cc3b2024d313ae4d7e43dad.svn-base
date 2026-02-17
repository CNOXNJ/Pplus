      *& DOS 01
      *01  HIER-COMM-AREA.
      *================================================================*
      *               E + S   M O D I F I C A T I O N S                *
      *=================================================================
      *  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
      * -------- ----- ----  -------------------------------------------
      * V-D225  1726 2006  FIXED LENGTH OF RETURN STATUS FIELD.        * V-D225
      *=================================================================
         02  ACTION-CODE        PIC X(1).
         02  TASK-KEY-IN        PIC S9(11) COMP-3.
         02  DEBUG-IND          PIC X(1).
             88  DEBUG-ON       VALUE 'Y'.
         02  ERROR-COUNT        PIC S9(9) COMP.
         02  SUCCESS-COUNT      PIC S9(9) COMP.
      *  02  RETURN-STATUS      PIC X(08).                               V-D225
      *      88  SUCCESSFUL     VALUE '        '.                        V-D225
      *      88  OPEN-FAILURE   VALUE 'OPENFAIL'.                        V-D225
      *      88  SELECT-FAILURE VALUE 'SELFAIL'.                         V-D225
      *      88  UPDATE-FAILURE VALUE 'UPDTFAIL'.                        V-D225
      *      88  PROCESS-FAILURE                                         V-D225
      *                         VALUE 'FAILURE '.                        V-D225
      *      88  HIERARCHY-FAILURE                                       V-D225
      *                         VALUE 'HIERFAIL'.                        V-D225
         02  RETURN-STATUS      PIC X(04).                               V-D225
             88  SUCCESSFUL     VALUE '    '.                            V-D225
             88  OPEN-FAILURE   VALUE 'OFAI'.                            V-D225
             88  SELECT-FAILURE VALUE 'SFAI'.                            V-D225
             88  UPDATE-FAILURE VALUE 'UFAI'.                            V-D225
             88  PROCESS-FAILURE                                         V-D225
                                VALUE 'PFAI'.                            V-D225
             88  HIERARCHY-FAILURE                                       V-D225
                                VALUE 'HFAI'.                            V-D225
         02  RETURN-SQLCODE     PIC S9(9) COMP.
         02  RETURN-ERROR-CODE  PIC X(4).
