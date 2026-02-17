000100*& DOS 01
000200*01  APAY-INDEX-RETURN-AREA.
000300*======================================= ========================*
000400*               E + S   M O D I F I C A T I O N S                *
000500*=================================================================
000600* SPR #  DATE     ID   RLSE DESCRIPTION                          *
000700* ------ -------- ---- ---- -----------                          *
000800* ENH669    02/21/2003 Z001309 INHERITANCE/DEFAULTING OF         * ENH669
000900*                              DISTRIBUTOR ATTRIBUTES            * ENH669
001000* ENH737    07/19/2004 CT07962 DISTRIBUTION TABLES, ADDITIONAL   * ENH737
001100*                              ACCOUNTS AND ACCOUNT POSTING      * ENH737
001200*                              PROCESS                           * ENH737
001300* ESM061    11/10/2004 Z000955 VESTING AND REVERSION OPTIONS AND * ESM061
001400*                              RULES ENHANCEMENT                 * ESM061
001500* ESM062    11/20/2004 Z000955 COMMISION VARIABLES ENHANCEMENT   * ESM062
001600* ESM064    01/20/2005 Z001575 COMMISSION EXTRACT                * ESM064
001700* ESM069   11/14/2005  Z001726 PREMIUM REFUND                    * ESM069
001800* ESM070   11/22/2005  Z001726 COVERAGES VERSUS PHASES           * ESM070
001900* SPR1184   01/11/2006 CT07962 FIX SO PRODUCT CODE OF BUSINESS IS* SPR1184
002000*                              USED TO POPULATE ACCOUNTING EXTRCT* SPR1184
002100*                              DURING PAY PROCESSING - AS OPPOSED* SPR1184
002200*                              TO ALWAYS FILLING IT WITH C1.     * SPR1184
002300* ESM085    07/02/2007 Z001923 NET PENDING PAY                   * ESM085
002400* ESM086    07/13/2007 Z002047 CAJX CAPABILITIES ENHANCEMENT     * ESM086
002500*                              TO UPDATE CHECK AMOUNT AND        * ESM086
002600*                              STATEMENT EXTRACT                 * ESM086
002700* PP0810    12/2007    Z002047 THIS COPYBOOK IS CREATED USING    * PP0810
002800*                              THE LINKAGE SECTION OF SERVICE    * PP0810
002900*                              LAYER OF MODULE OTIOPY1           * PP0810
      * ENH905    02/09      Z002135 LICENSING AND APPOINTMENT         * ENH905
      * ENH964    05/09      Z002135 AGENT PORTAL                      * ENH964
      * MOD032  04584 07/04  EXPAND ACCOUNT NUMBER TO 20 BYTES         *MOD032
      * 104698    10/07/2010  SHK    INSTALL BASE SYSTEM 09.1.0        *  104698
      * P10023    05/08/20 2042891753 P+ CICS REGION ABEND FIX         *  104698
      *                               PTASK0010023                     *  104698
F55964* 55964     06/02/22   CNO4ZK  DSS-F CYCLE CONSOLIDATION         *
003000*=================================================================
003100     03  APAY-HEADER.
003200         05  NUMBER-OF-OCCURRENCES           PIC 999.
003300         05  MORE-OCCURS-INDICATOR           PIC X.
003400             88  MORE-OCCURRENCES-EXIST      VALUE 'Y'.
003500             88  NO-MORE-OCCURRENCES-EXIST   VALUE 'N'.
003600         05  NEXT-KEY                        PIC X(100).
003700         05  NET-PEND-PAY-BAL                PIC X(13).            ESM085
003800         05  AGNT-PRI-ACCT-BAL               PIC X(13).            ESM085
               05  NEXT-SCHEDULED-PAY-DATE         PIC 9(8).             ENH964
      *** SHK *** 10/07/2010 ************************ START ***********   104698
003900*    03  APAY-OCCURS-DATA   OCCURS 787 TIMES.                       104698
P10023*    03  APAY-OCCURS-DATA   OCCURS 780 TIMES.                       104698
P10023     03  APAY-OCCURS-DATA   OCCURS 777 TIMES.                       104698
      *** SHK *** 10/07/2010 ************************ END   ***********   104698
004000         05 COMPANY-CODE                 PIC X(3).
004100         05 PAID-AGENT-ID                PIC X(10).
004200         05 PROCESS-DATE                 PIC 9(8).
004300         05 EFFECTIVE-DATE               PIC 9(8).
004400         05 POLICY-NUMBER                PIC X(15).
004500         05 COVERAGE-SEQ-NO              PIC XX.
004600         05 PAID-AGENT-LEVEL             PIC 99.
004700         05 TRANS-ID                     PIC X(4).
004800         05 DISTRIB-AGENT-ID             PIC X(10).                ENH737
004900         05 DISTRIB-ACCT-ID              PIC X(6).                 ENH737
005000         05 DATE-PROCESSED               PIC S9(7) COMP-3.
005100         05 TIME-PROCESSED               PIC S9(7) COMP-3.
005200         05 WRIT-AGT-ROLE-CD             PIC X(2).
005300         05 WRITING-AGENT-ID             PIC X(10).
005400         05 WRITING-AGENT-PROF           PIC X(3).
005500         05 AGENT-NUMBER-EARN            PIC X(13).
005600         05 ORIG-TRX-CODE                PIC X(4).
005700         05 PAY-DESCRIPTION              PIC X(100).
005800         05 ORIGINATOR-CODE              PIC X(8).
005900         05 ISSUE-DATE                   PIC 9(8).
006000         05 STAT-COMPANY-CODE            PIC X(3).
006100         05 DISTRIBUTOR-NUMBER           PIC X(6).
006200         05 AGENCY-NUMBER                PIC X(6).
006300         05 ADVANCE-PLAN-CODE            PIC X(6).
006400         05 RETAINED-AMT-OFF             PIC S9(9)V99 COMP-3.
006500         05 COMM-CALC-RULE               PIC X.
006600         05 FILE-CODE                    PIC S9(5) COMP-3.
006700         05 REVERSAL-CODE                PIC X.
006800         05 AGENT-FILE-CODE              PIC S9(9) COMP-3.
006900         05 PRODUCER-GRP-CODE            PIC XX.
007000         05 COMM-PERCENT-SPL             PIC S9(3)V99 COMP-3.
007100         05 FUND-NUMBER                  PIC X(03).
007200         05 PRODUCTION-PCT-SPL           PIC S9(3)V99 COMP-3.
007300         05 MISC-RPT-DATA1               PIC X(10).
007400         05 MISC-RPT-DATA2               PIC X(10).
007500         05 COV-PLAN-CODE                PIC X(6).
007600         05 POLICY-EFF-DATE              PIC 9(8).
007700         05 PREMIUM-DUE-DATE             PIC 9(8).
007800         05 PCT-PAID                     PIC S9(3)V99 COMP-3.
007900         05 NUM-MONTHS-PAID              PIC 9(3).
008000         05 PCT-MON-USE-CODE             PIC X.
008100         05 PREMIUM-AMOUNT               PIC S9(9)V99 COMP-3.
008200         05 BASIS-AMOUNT                 PIC S9(9)V99 COMP-3.
008300         05 PAYMENT-SOURCE               PIC XX.
008400         05 BUSINESS-CODE                PIC X(2).
008500         05 COMM-RATE                    PIC S9(6)V9(5) COMP-3.
008600         05 COMM-AMT                     PIC S9(8)V9(3) COMP-3.
008700         05 MEMO-CODE                    PIC X(2).
008800         05 SOURCE-CODE                  PIC X(2).
008900         05 RPT-TO-STATM-IND             PIC X(1).
009000         05 ADJ-EARNINGS-IND             PIC X(1).
009100         05 ENTRY-DEF-CODE               PIC X(1).
009200         05 AMOUNT-PAID                  PIC S9(9)V99 COMP-3.
009300         05 ADVANCE-BASIS                PIC X(1).
009400         05 PAYMENT-FILE-CODE            PIC S9(5) COMP-3.
009500         05 PAYMENT-EFF-DATE             PIC X(8).
009600         05 REVERT-CODE                  PIC X.
009700         05 PAYMENT-ACCOUNT              PIC XX.
009800         05 DURATION                     PIC 99.
009900         05 INSURED-LAST-NAME            PIC X(35).
010000         05 PAYMENT-MODE                 PIC XX.
               05 ACCOUNT-NUMBER               PIC X(20).               MOD032
010100*        05 ACCOUNT-NUMBER               PIC X(11).               MOD032
010200         05 ISSUE-STATE                  PIC XXX.
010300         05 PAID-AGENT-NUMBER            PIC X(13).
010400         05 PAY-SUBORD-AGENT             PIC X(13).
010500         05 PAY-SUB-LEVEL                PIC 99.
010600         05 DEDUCT-OCCURRENCE            PIC 99.
010700         05 PAYOFF-OCCURRENCE            PIC 99.
010800         05 BILLING-CLIENT-NUM           PIC X(15).
010900         05 REFERRAL-FEE-IND             PIC X(01).
011000         05 EXP-ALL-CALC-RULE            PIC X.
011100         05 PREMIUM-CATEGORY             PIC X.
011200         05 CHECK-DATE                   PIC 9(8).
011300         05 CHECK-NUMBER                 PIC 9(6).
011400         05 DEBIT-CREDIT-CODE            PIC X.
011500         05 ACCTG-GEN-IND                PIC X.
011600         05 LINE-OF-BUSINESS-CODE        PIC X(03).
011700         05 HOLD-CODE                    PIC X(1).
011800         05 COMMISSION-METHOD            PIC X.
011900         05 MARKET-GROUP-CODE            PIC X(5).
012000         05 AGT-PAY-RC-CNT-IND           PIC X.
012100         05 TRADE-PART-ID-NUM            PIC X(20).
012200         05 CLEARINGHOUSE-NAME           PIC X(30).
012300         05 TRADE-PRT-CTL-NUM            PIC X(30).
012400         05 CLEAR-CTL-NUM                PIC X(30).
012500         05 DIST-CUST-ACCT-NUM           PIC X(30).
012600         05 DIST-TRX-ID-NUM              PIC X(30).
012700         05 APPL-CTL-NUM                 PIC X(20).
012800         05 PLAN-EFF-DATE                PIC 9(08).
012900         05 UNDER-ACCEPT-DATE            PIC 9(08).
013000         05 PLAN-NAME                    PIC X(80).
013100         05 PLAN-STATE-CODE              PIC X(03).
013200         05 COMM-OPTION-CODE             PIC X(04).
013300         05 BANDED-TOT-PREM              PIC S9(9)V99 COMP-3.
013400         05 ADMN-CLASS-CODE              PIC X(02).
013500         05 ADMN-POST-NUMBER             PIC X(12).
013600         05 REGION-NUMBER                PIC X(05).
013700         05 WACC-INDICATOR               PIC X(01).
013800         05 CONTRACT-TYPE                PIC X(06).
013900         05 BILLING-INDICATOR            PIC X(1).
014000         05 FICA-IND                     PIC X.
014100         05 TRANSL-NUMBER                PIC X(10).
014200         05 PLAN-ID                      PIC X(15).
014300         05 PLAN-FIRST-PREM-DT           PIC 9(08).
014400         05 TEN35-IND                    PIC X.
014500         05 PRODUCT-TYPE                 PIC X(10).                ENH669
014600         05 POSITION-TYPE-IND            PIC X(2).                 ENH669
014700         05 DISTRIBUTION-HISTORY-PAY-DATA.                         ENH737
014800            10 POSTING-DATE                 PIC X(8).              ENH737
014900            10 DISTRIBUTION-AMOUNT          PIC S9(9)V99 COMP-3.   ENH737
015000            10 TOTAL-POSTING-AMOUNT         PIC S9(9)V99 COMP-3.   ENH737
015100            10 POSTING-AMOUNT-SIGN          PIC X.                 ENH737
015200            10 DISTRIBUTION-SPLIT           PIC 9(3).              ENH737
015300            10 DISTRIBUTION-ROUNDED-IND     PIC X(1).              ENH737
015400            10 DIST-TABLE-ID                PIC X(3).              ENH737
015500            10 DEBIT-CREDIT-IND             PIC X(1).              ENH737
015600            10 DIST-MEMO-CODE               PIC X(2).              ENH737
015700            10 SOURCE-SYSTEM-CODE           PIC X(2).              ENH737
015800            10 DISTRIBUTION-ACCESS-DATE     PIC X(8).              ENH737
015900            10 COMP-ELEMENT-OR-GROUP        PIC X(6).              ENH737
016000            10 PRODUCT-OR-GROUP             PIC X(8).              ENH737
016100            10 POSTING-CONTROL-NUMBER       PIC 9(6).              ENH737
016200            10 DETAIL-COMPENSATION-ELEMENT  PIC X(6).              ENH737
016300            10 NON-DISTRIBUTION-ACCOUNT-ID  PIC X(6).              ENH737
016400         05 DISTRIBUTION-HISTORY-CONT-DATA.                        ENH737
016500            10 PAY-PROCESS-IND              PIC X(1).              ENH737
016600            10 PRIMARY-ACCOUNT-IND          PIC X(1).              ENH737
016700         05 RECORD-TYPE                        PIC X.
016800         05 ADDITIONAL-INFO-TWO.                                   ESM061
016900            10 VESTING-PERCENT     PIC S9(08)V9(03) COMP-3.        ESM061
017000            10 NUMBER-OF-LIVES     PIC S9(07) COMP-3.              ESM062
017100            10 RECEIVER-ID                  PIC X(10).             ESM064
017200         05 DIST-HISTORY-CONT-DATA-TWO.                            ENH737
017300            10 STATEMENT-AGENT              PIC X(10).             ENH737
017400            10 PAY-RECORD-TYPE              PIC X.                 ENH737
017500         05 ASSIGNEE-TAX-ID                 PIC X(16).             ENH688
017600         05 DECREASE-TAX-INC                PIC X(01).             ENH688
017700         05 EARNINGS-DIRECTION-IND          PIC X(01).             ENH737
017800         05 CONTRA-PREMIUM-IND              PIC X(01).             ESM069
017900         05 COMM-RTE-VAR-CDE-A              PIC X(02).             ESM070
018000         05 COMM-RTE-VAR-CDE-B              PIC X(02).             ESM070
018100         05 COMM-RTE-VAR-CDE-C              PIC X(02).             ESM070
018200         05 PRODUCT-CODE                    PIC X(02).             SPR1184
018300         05 UPDATE-CHECK-AMT-IND            PIC X(1).              ESM086
               05 HELD-INDICATOR                  PIC X.                 ENH905
159771         05 LICENSE-ERROR-CODE              PIC X(04).             ENH905
F55964         05 NSF-INDICATOR                   PIC X(01).             ENH905
