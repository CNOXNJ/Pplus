000100*& DOS 01
000200*01  AGENT-ACCOUNT-ADJUSTMENT-TRX.
000210*================================================================*
000220*                  COPYBOOK MODIFICATIONS                        *
000230*================================================================*
000240*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000250* -------- ----- ----  ------------------------------------------*
000260* SPR3904  V338  2003  EARNINGS SOURCE / BUSINESS CODE COMBOS.   *
000270* ENH669 CT04962 2/07  ADD TEMPLATE FUNCTIONALITY; PAY FREQUENCY *
000280* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   *
000290*                      MID-TIER FUNCTIONALITY                    *
000291* ENH688 KSRINIV 02/05 ASSIGNEE PROCESSING                       *
000292* ENH737 CT07962 02/05 DISTRIBUTION TABLES, ADDITIONAL ACCOUNTS  *
000293*                      AND ACCOUNT POSTING PROCESS.              *
000294* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000295*                      USED AT THE FRONT END                     * PP0810
      * MOD008   V132  6/04  ADD STATE CODE                            *MOD008
      * MOD032 CT04584 7/04  EXPAND ACCOUNT NUMBER TO 20 BYTES         *MOD032
000296*================================================================*
000300     05  RDW-LENGTH                        PIC S9(04) COMP.
000400     05  FILLER                            PIC X(02).
000500     05  TRX-COMMON-AREA-KEY.
000600         10  COMPANY-CODE                  PIC X(03).
000700         10  POLICY-NUMBER                 PIC X(15).
001100         10  AGENT-ID                      PIC X(10).
001200         10  AGENT-PROFILE                 PIC X(03).
001300         10  TRX-CODE                      PIC X(04).
001400             88  AGENT-ADJUSTMENT-TRX      VALUE  'CAJ '.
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
004400             88  VANTAGE-ONE               VALUE 'V1'.
004500             88  UNIVERSAL-LIFE            VALUE 'UL'.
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
005398         10  ADMN-POST-NUMBER              PIC X(12).
005399*        10  FILLER                        PIC X(55).              PP0810
005400         10  PPLUS-TRX-COMMON-FETCH-DATA.                          PP0810
005410             15 ORIG-EFFECTIVE-DATE        PIC 9(08).              PP0810
005420             15 RECORD-TYPE                PIC X(01).              PP0810
005430             15 ACTION-IND                 PIC X(01).              PP0810
005440             15 HISTORY-PROCESS-DATE       PIC 9(08).              PP0810
005450             15 PPLUS-FUTURE-USE           PIC X(37).              PP0810
005460         10  ERROR-AREA.
005500             15  ERROR-CODE                PIC X(04)
005600                        OCCURS 10 TIMES.
005610
005611
005612         10  FUND-NUMBER                   PIC X(03).
005613         10  FILLER                        PIC X(38).
005614
005615
005620     05  BROKER-DEALER-INFO.
005630         10  TRADE-PARTNER-ID-NUM          PIC X(20).
005640         10  CLEARINGHOUSE-NAME            PIC X(30).
005650         10  TRADE-PARTNER-CTL-NUM         PIC X(30).
005660         10  CLEARINGHOUSE-CTL-NUM         PIC X(30).
005670         10  DISTRIB-CUST-ACCT-NUM         PIC X(30).
005680         10  DISTRIB-TRX-ID-NUM            PIC X(30).
005690         10  APPLICATION-CTL-NUM           PIC X(20).
005691         10  FILLER-FUTURE-USE             PIC X(68).
005700     05  TRANSACTION-DATA.
005800         10  DESCRIPTION                   PIC X(40).
005900         10  ACCOUNT-AFFECTED              PIC X(4).
006000             88  AFFECT-PRIMARY-ACCT       VALUE 'PRIM'.
006100             88  AFFECT-SECONDARY-1-ACCT   VALUE 'SEC1'.
006200             88  AFFECT-SECONDARY-2-ACCT   VALUE 'SEC2'.
006300             88  AFFECT-DEFFERED-ACCT      VALUE 'DEFR'.
006310             88  AFFECT-ASSIGNEE-ACCT      VALUE 'ASSN'.          ENH688
006320             88  VALID-ACCOUNT-AFFECTED    VALUES 'ASSN' 'SEC1'   ENH688
006330                 'SEC2' 'DEFR' 'PRIM'.                            ENH688
      *** CSC *** 07/2004 *************************** START *********** MOD032
006400*        10  OFFSET-ACCOUNT-NUMBER         PIC X(11).             MOD032
               10  OFFSET-ACCOUNT-NUMBER         PIC X(20).             MOD032
      *** CSC *** 07/2004 *************************** END   *********** MOD032
006500         10  FILLER                        PIC X(11).
006600         10  ADJUSTMENT-AMOUNT-X.
006610             15  ADJUSTMENT-AMOUNT         PIC S9(9)V99 COMP-3.
006700         10  CHECK-DATE.
007001             15  CHECK-MM                  PIC 9(2).
007002             15  CHECK-DD                  PIC 9(2).
007003             15  CHECK-YYYY                PIC 9(4).
007100         10  CHECK-NUMBER                  PIC X(6).
007200         10  DEBIT-CREDIT-CODE             PIC X.
007300         10  ACCTG-GENERATION-IND          PIC X.
007400             88  NON-JOURNALIZED-ADJUSTMENT VALUE 'Y'.
007500             88  JOURNALIZED-ADJUSTMENT     VALUE 'N'.
007704         10  EARNINGS-SOURCE-R             PIC X(2).
007600         10  EARNINGS-SOURCE REDEFINES  
                   EARNINGS-SOURCE-R             PIC 9(2).
007700***          88  VALID-EARNINGS-SOURCE VALUES 1 THRU 17.          SPR3904
007701             88  VALID-EARNINGS-SOURCE VALUES 1 THRU 22.          SPR3904
007702             88  AGENT-LEVEL-EARN-SOURCE   VALUES 1 THRU 10.      SPR3904
007703             88  BUSI-LEVEL-EARN-SOURCE    VALUES 11 THRU 22.     SPR3904
007711         10  BUSINESS-CODE-R               PIC X(2).
007710         10  BUSINESS-CODE REDEFINES                  
007712             BUSINESS-CODE-R               PIC 9(2).
007720         10  PRODUCT-TYPE                  PIC X(10).             ENH669
      *** CSC *** 06/2004 *************************** START *********** MOD008
               10  STATE-CODE                    PIC X(03).             MOD008
      *** CSC *** 06/2004 *************************** END   *********** MOD008
007721         10  ASSIGNEE-TAX-ID.                                     ENH688
007722             15  ASSIGNEE-TAX-NUMBER       PIC X(15).             ENH688
007723             15  ASSIGNEE-SUFFIX           PIC X.                 ENH688
007724         10  DECREASE-TAX-INC              PIC X.                 ENH688
007725             88 DECR-TAXABLE-INCOME-YES    VALUE 'Y'.             ENH688
007726             88 DECR-TAXABLE-INCOME-NO     VALUE 'N'.             ENH688
007727             88 DECR-TAXABLE-INCOME-NA     VALUE SPACE.           ENH688
007728             88 DECR-TAX-INCOME-YES-NO     VALUES 'Y' 'N'.        ENH688
007729         10  AGENT-ACCOUNT-ID              PIC X(6).              ENH737
007730         10  COMP-ELEMENT-OR-GROUP         PIC X(6).              ENH737
007731         10  PRODUCT-GROUP                 PIC X(8).              ENH737
007732         10  DIST-MEMO-CODE                PIC X(2).              ENH737
007733         10  LEGACY-ID                     PIC X(10).             ENH737
007734         10  BATCH-CONTROL-NUMBER          PIC 9(6).              ENH737
      *** CSC *** 07/2004 *************************** START *********** MOD032
               10  FILLER                        PIC X(151).            MOD032
007735*        10  FILLER                        PIC X(163).            MOD032
      *** CSC *** 07/2004 *************************** END   *********** MOD032
007736*        10  FILLER                        PIC X(201).            ENH737
007740*        10  FILLER                        PIC X(218).            ENH688
007800*        10  FILLER                        PIC X(228).            ENH669
