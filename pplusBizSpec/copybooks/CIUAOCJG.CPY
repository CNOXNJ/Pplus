000100*& DOS 01
000200*01  AGENT-PRE-CALC-ADJUSTMENT-TRX.
000210*================================================================*
000220*                  COPYBOOK MODIFICATIONS                        *
000230*================================================================*
000240*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000250* -------- ----- ----  ------------------------------------------*
000260* ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
000270* SPR738 CT08422 1/04  CORRECT POLICY DURATION VALUES            * REL2.4
000280* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000290*                      MID-TIER FUNCTIONALITY                    * REL2.4
000291* ENH737 CT07962 2/05  DISTRIBUTION TABLES, ADDITIONAL ACCOUNTS  * ENH737
000292*                      AND ACCOUNT POSTING PROCESS.              *
000293* ESM086 Z002047 7/07  CAJX CAPABILITIES ENHANCEMENT TO UPDATE   * ESM086
000294*                      CHECK AMOUNT AND STATEMENT EXTRACT        * ESM086
000295* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000296*                      USED AT THE FRONT END                     * PP0810
      * ENH906 CT07962 11/08 GOALS AND ACHIEVEMENTS                    * ENH906
      * MOD008   V132  5/04  ADD STATE CODE                            *  MOD008
      * MOD032 CT04584 7/04  EXPAND ACCOUNT NUMBER TO 20 BYTES         *  MOD032
      * 40328    SHK   7/05  ADD FIELDS FOR PRE-CALC PROJECT           *   40328
000297*================================================================*
000300     05  RDW-LENGTH                        PIC S9(04) COMP.
000400     05  FILLER                            PIC X(02).
000500     05  TRX-COMMON-AREA-KEY.
000600         10  COMPANY-CODE                  PIC X(03).
000700         10  POLICY-NUMBER                 PIC X(15).
001100         10  AGENT-ID                      PIC X(10).
001200         10  AGENT-PROFILE                 PIC X(03).
001300         10  TRX-CODE                      PIC X(04).
001400             88  PRECALC-COMMISSION-TRX    VALUE  'CAJX'.
001500         10  EFFECTIVE-DATE.
001600             15  EFFECTIVE-YYYY            PIC 9(04).
001700             15  EFFECTIVE-MM              PIC 9(02).
001800             15  EFFECTIVE-DD              PIC 9(02).
001900         10  ONLINE-DATE-TIME-STAMP.
002000             15  DATE-PROCESSED            PIC 9(07) COMP-3.
002100             15  TIME-PROCESSED            PIC 9(07) COMP-3.
002200         10  GROUP-PROCESS-INDICATOR       PIC  X(01).
002210             88  CLIENT-LEVEL              VALUE 'C' 'G'.
002211             88  GROUP-PLAN-LEVEL          VALUE 'G'.
002220             88  POLICY-LEVEL              VALUE 'P'.
002230         10  FILLER                        PIC  X(10).
002300     05  HEADER-INFO.
002400         10  ORIGINATOR-INFO.
002500             15  OPER-ID                   PIC X(04).
002600             15  TERM-ID                   PIC X(04).
002700             15  ORIGINATOR-CODE           PIC X(08).
002800         10  ONLINE-DELETED-REVISED-IND    PIC X(01).
002900             88  DELETED-TRANSACTION       VALUE 'D'.
003000             88  REVISED-TRANSACTION       VALUE 'R'.
003100         10  SORT-CLASS-CODE               PIC 9(01).
003200         10  SORT-SEQUENCE                 PIC 9(03).
003300         10  SORT-DATE.
003400             15  SORT-YYYY                 PIC 9(04).
003500             15  SORT-MM                   PIC 9(02).
003600             15  SORT-DD                   PIC 9(02).
003700         10  FILE-CODE-X.
003710             15  FILE-CODE                 PIC S9(05) COMP-3.
003800         10  PROCESS-DATE.
003900             15  PROCESS-YYYY              PIC 9(04).
004000             15  PROCESS-MM                PIC 9(02).
004100             15  PROCESS-DD                PIC 9(02).
004200         10  SYSTEM-SOURCE-CODE            PIC  X(02).
004300             88  ONLINE-TRX                VALUE 'OL'.
004400             88  VANTAGE-ONE               VALUE 'V1' 'VR'.
004410             88  VANTAGE-ONE-REALTIME      VALUE 'VR'.
004500             88  UNIVERSAL-LIFE            VALUE 'UL'.
004510             88  RPG-GENERATED             VALUE 'RP'.
004600         10  REVERSAL-CODE                 PIC X(01).
004700             88  REVERSAL-TRX              VALUE 'R'.
004710         10  REVERSAL-DATE.
004720             15  REVERSAL-YYYY             PIC  9(04).
004730             15  REVERSAL-MM               PIC  9(02).
004740             15  REVERSAL-DD               PIC  9(02).
004750         10  REVERSAL-FILE-CODE-X.
004760             15  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
004800         10  SOURCE-OF-TRX-CODE            PIC  X.
004900             88  INTERNAL-REVERSAL         VALUE '1'.
005000             88  EXTERNAL-TRX              VALUE '2'.
005100             88  INTERNAL-TRX              VALUE '3'.
005200             88  REAPPLY-TRX               VALUE '4'.
005210             88  REAPPLY-TRX               VALUE '4'.
005220         10  TRX-AMOUNT-X.
005221             15  TRX-AMOUNT                PIC S9(9)V99 COMP-3.
005230         10  ADMIN-SEQUENCE-NO-X.
005231             15  ADMIN-SEQUENCE-NO         PIC S9(11)   COMP-3.
005240         10  COVERAGE-SEQUENCE-NO          PIC XX.
005250         10  EXPLODE-INDICATOR             PIC X.
005260         10  PRODUCT-CODE                  PIC XX.
005270             88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
005280                                              'A4'.
005290             88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
005300             88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
005310             88  UL-PRODUCT             VALUE 'U1' 'U2'.
005320             88  COMMISSION-PRODUCT     VALUE 'C1'.
005330         10  FILLER                        PIC X(5).
005340         10  CLIENT-CONTROL-NUMBER.
005350             15  SYSTEM-DATE.
005360                 20  SYSTEM-YEAR            PIC 9(2).
005370                 20  SYSTEM-MONTH           PIC 9(2).
005380                 20  SYSTEM-DAY             PIC 9(2).
005390             15  HOUR-AND-MINUTE            PIC 9(4).
005391             15  INTERN-EXTERN-IND          PIC X.
005392                 88  EXTERNAL-EXPL-TRX      VALUE 'E'.
005393                 88  INTERNAL-EXPL-TRX      VALUE 'I'.
005394             15  BATCH-CODE                 PIC XX.
005395                 88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
005396             15  SEQUENCE-NO                PIC 9(5).
005397         10  CLIENT-ID-NUMBER               PIC X(15).
005398*        10  FILLER                         PIC X(67).             PP0810
005399         10  ADMN-POST-NUMBER               PIC X(12).             PP0810
005400         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
005401             15 ORIG-EFFECTIVE-DATE         PIC 9(08).             PP0810
005402             15 RECORD-TYPE                 PIC X(01).             PP0810
005403             15 ACTION-IND                  PIC X(01).             PP0810
005404             15 HISTORY-PROCESS-DATE        PIC 9(08).             PP0810
005405             15 PPLUS-FUTURE-USE            PIC X(37).             PP0810
005410         10  ERROR-AREA.
005500             15  ERROR-CODE                PIC X(04)
005600                        OCCURS 10 TIMES.
005601         10  FILLER                        PIC X(41).
005602     05  BROKER-DEALER-INFO.
005603         10  TRADE-PARTNER-ID-NUM          PIC X(20).
005604         10  CLEARINGHOUSE-NAME            PIC X(30).
005606         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
005608         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
005609         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
005610         10  DISTRIB-TRX-ID-NUM            PIC X(30).
005611         10  APPLICATION-CTL-NUM           PIC X(20).
005612         10  FILLER-FUTURE-USE             PIC X(68).
005700     05  TRANSACTION-DATA.
006600         10  PRE-CALCULATED-AMOUNT         PIC S9(9)V99 COMP-3.
007200         10  DEBIT-CREDIT-CODE             PIC X.
007300         10  ACCTG-GENERATION-IND          PIC X.
007400             88  NON-JOURNALIZED-ADJUSTMENT VALUE 'Y'.
007500             88  JOURNALIZED-ADJUSTMENT     VALUE 'N'.
      ****  MOD032  ****  CT04584 *********** START ********************  MOD032
007600*        10  ACCOUNT-NUMBER                PIC X(11).               MOD032
               10  ACCOUNT-NUMBER                PIC X(20).               MOD032
      ****  MOD032  ****  CT04584 *********** END   ********************  MOD032
007610         10  EARNINGS-SOURCE-R             PIC X(2).
               10  EARNINGS-SOURCE REDEFINES
                   EARNINGS-SOURCE-R             PIC 9(2).
007700             88  VALID-EARNINGS-SOURCE VALUES 1 THRU 22.
007701             88  AGENT-LEVEL-EARN-SOURCE VALUE 1 THRU 10.
007702             88  BUSI-LEVEL-EARN-SOURCE  VALUE 11 THRU 22.
007703             88  CSC-RESERVED-VALUES     VALUE 23 THRU 44.
007710         10  BUSINESS-CODE-R               PIC X(2).
               10  BUSINESS-CODE REDEFINES
                   BUSINESS-CODE-R               PIC 9(2).
007800         10  PAYMENT-INDICATOR             PIC X.
007810             88  VALID-PAYMENT-IND         VALUE 'N' 'Y'.
007820             88  NO-UPDATE-EARNINGS        VALUE 'N'.
007822             88  YES-UPDATE-EARNINGS       VALUE 'Y'.
007824         10  COMMISSION-TYPE               PIC X.
007825             88  REGULAR-COMMISSION   VALUE 'R'.
007826             88  TRAIL-COMMISSION     VALUE 'T'.
007830         10  PREMIUM-AMOUNT-X.
007831             15  PREMIUM-AMOUNT            PIC S9(9)V99 COMP-3.
007840         10  WRITING-AGENT-INFO.
007850             15  WRITING-AGENT-ID          PIC X(10).
007860             15  WRITING-AGENT-PROFILE     PIC X(03).
007861         10  PAID-AGENT-LEVEL-R             PIC X(2).
               10  PAID-AGENT-LEVEL REDEFINES
                   PAID-AGENT-LEVEL-R             PIC 9(02).
007870         10  INSURED-NAME                  PIC X(15).
007880         10  POLICY-NUMBER                 PIC X(15).
007900         10  POLICY-DURATION               PIC 9(2).
007901******* SPR738 ***** 8422 ******* 01/06/04 **** START **********  REL2.5
007910*            88  VALID-DURATION-IND        VALUE 00  THRU 99.     REL2.5
007911             88  VALID-DURATION-IND        VALUE 01  THRU 99.     REL2.5
007912******* SPR738 ***** 8422 ******* 01/06/04 ****  END  **********  REL2.5
007913             88  FIRST-YEAR-DURATION       VALUE 01.
007914             88  RENEWAL-YEAR-DURATION     VALUE 02  THRU 99.
007915         10  PLAN-CODE                     PIC X(6).
007920         10  COMM-PERCENT-SPLIT-X.
007921             15  COMM-PERCENT-SPLIT        PIC S9(3)V99 COMP-3.
007922         10  COMMISSION-RATE-X.
007923             15  COMMISSION-RATE           PIC S9(3)V9(3) COMP-3.
007924             15  COMMISSION-RATE-2   REDEFINES
007925                 COMMISSION-RATE           PIC S9(4)V9(2) COMP-3.
007926         10  STATUTORY-COMPANY-CODE        PIC X(03).
007930         10  DESCRIPTION                   PIC X(20).
007940         10  PRODUCT-TYPE                  PIC X(10).             ENH669
      ****  MOD008  ****  V132 ************** START ********************  MOD008
               10  STATE-CODE                    PIC X(03).               MOD008
      ****  MOD008  ****  V132 ************** END   ********************  MOD008
      *** SHK *** 07/21/2005 **************** START ********************   40328
               10  PAYMENT-MODE                  PIC XX.                   40328
               10  ISSUE-DATE.                                             40328
                   15  ISSUE-YY                  PIC 9(4).                 40328
                   15  ISSUE-MM                  PIC 99.                   40328
                   15  ISSUE-DD                  PIC 99.                   40328
               10  ISSUE-DATE-R                  REDEFINES                 40328
                   ISSUE-DATE                    PIC 9(8).                 40328
               10  PAID-TO-DATE                  PIC 9(8).                 40328
               10  LONG-PLAN-CODE                PIC X(8).                 40328
               10  LINE-OF-BUSINESS              PIC X(3).                 40328
      *** SHK *** 07/21/2005 **************** END   ********************   40328
007941         10  AGENT-ACCOUNT-ID              PIC X(6).              ENH737
007942         10  COMP-ELEMENT-OR-GROUP         PIC X(6).              ENH737
007943         10  PRODUCT-GROUP                 PIC X(8).              ENH737
007944         10  DIST-MEMO-CODE                PIC X(2).              ENH737
007945         10  LEGACY-ID                     PIC X(10).             ENH737
007946         10  BATCH-CONTROL-NUMBER          PIC 9(6).              ENH737
007947         10  STATEMENT-INDICATOR           PIC X.                  ESM086
007948             88  VALID-STATEMENT-IND       VALUE 'N' 'Y'.          ESM086
007949             88  NO-UPDATE-STATEMENT       VALUE 'N'.              ESM086
007950             88  YES-UPDATE-STATEMENT      VALUE 'Y'.              ESM086
007951         10  UPDATE-CHECK-AMT-IND          PIC X.                  ESM086
007952             88  VALID-CHECK-AMT-IND       VALUE 'N' 'Y'.          ESM086
007953             88  NO-UPDATE-CHECK-AMT       VALUE 'N'.              ESM086
007954             88  YES-UPDATE-CHECK-AMT      VALUE 'Y'.              ESM086
               10  BW-PLAN-ID                    PIC X(8).               ENH906
      *** SHK *** 07/21/2005 **************** START ********************   40328
      *        10  FILLER                        PIC X(142).               40328
               10  FILLER                        PIC X(101).               40328
      *** SHK *** 07/21/2005 **************** END   ********************   40328
007955*        10  FILLER                        PIC X(150).             ESM086 
007956*        10  FILLER                        PIC X(152).             ESM086 
007960*        10  FILLER                        PIC X(190).            ENH737  
008000*        10  FILLER                        PIC X(200).            ENH669  
