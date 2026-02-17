000100*& DOS 01
000200*01  POLHIST-INDEX-RETURN-AREA.
000300*================================================================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  -------------------------------------------
000800*                                                                *
000900*=================================================================
001000* SPR #  DATE       ID    RLSE  DESCRIPTION                      *
001100* ------ -------- ------  ----  ----------------------------------
001200*ENH-T0075 Z000955 2003 MORE SHOULD NOT BE ON WHEN HAVING        *
001300*                       RECORDS EQUAL TO OR LESS THAN 250.       *
001400* V-C313 08122003 8422    1.5   CARRY FUND NUMBER TO HISTORY PAGE* ENH1.5
001500* ESM062  Z000955 11/04         COMMISSION VARIABLES ENHANCEMENT * ESM062
001600* ESM069  CT07962 11/04         PREMIUM REFUND ENHANCEMENT       * ESM069
001700* ESM077  Z001726 01/06         INSURED LAST NAME CHANGE         * ESM077
001800* ESM070  Z001726 05/13         COMM RATE VARIATION CODE FIELD   * ESM070
001900* PP0810  Z002047 12/07 THIS COPYBOOK IS CREATED USING THE       * PP0810
002000*                       LINKAGE SECTION OF SERVICE LAYER         * PP0810
002100*                       MODULE OTIOAH1                           * PP0810
      * 101802 02/18/2010  SHK        ADD PREMIUM CATEG TO HIST DISPLY *  101802
002200******************************************************************
002300     03  POLHIST-HEADER.
002400         05  NUMBER-OF-OCCURRENCES       PIC 999.
002500         05  MORE-OCCURS-INDICATOR       PIC X.
002600             88  MORE-OCCURRENCES-EXIST  VALUE 'Y'.
002700             88  NO-MORE-OCCURRENCES-EXIST VALUE 'N'.
002800         05  NEXT-KEY                    PIC X(100).
002900****ENH-T0075********Z000955*******START***********************
003000*    03  POLHIST-INDEX-LINE OCCURS 350 TIMES.
003100     03  POLHIST-INDEX-LINE OCCURS 999 TIMES.
003200****ENH-T0075********Z000955*******END*************************
003300         05  COMPANY-CODE            PIC X(3).
003400         05  POLICY-NUMBER           PIC X(15).
003500         05  PROCESS-DATE            PIC 9(08).
003600         05  EFFECTIVE-DATE          PIC 9(08).
003700         05  TRX-CODE                PIC X(04).
003800         05  REVERSAL-CODE           PIC X.
003900         05  COVERAGE-SEQUENCE-NO    PIC XX.
004000         05  TRX-AMOUNT              PIC S9(9)V99 COMP-3.
004100         05  POLICY-FILE-CODE        PIC S9(5)    COMP-3.
004200         05  REVERSAL-FILE-CODE      PIC S9(5)    COMP-3.
004300         05  ADMN-POST-NUMBER        PIC X(12).
004400         05  BASIS-AMOUNT            PIC S9(9)V99 COMP-3.
004500         05  PLAN-CODE               PIC X(6).
004600         05  TEN35-IND               PIC X(01).                    ENH1.5
004700         05  FUND-NUMBER             PIC X(03).                    V-C313
004800         05  NUMBER-OF-LIVES         PIC S9(07)   COMP-3.          ESM062
004900         05  ISSUE-STATE             PIC X(03).                    ESM062
005000         05  CONTRA-PREMIUM-IND      PIC X(01).                    ESM069
005100         05  INSURED-LAST-NAME       PIC X(35).                    ESM077
005200         05  COMM-RATE-VAR-CD-A      PIC X(02).                    ESM070
005300         05  COMM-RATE-VAR-CD-B      PIC X(02).                    ESM070
005400         05  COMM-RATE-VAR-CD-C      PIC X(02).                    ESM070
      *** SHK *** 02/18/2010 ************************ START ***********   101802
               05  PREMIUM-CATEGORY        PIC X.                         101802
      *** SHK *** 02/18/2010 ************************ END   ***********   101802
