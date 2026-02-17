000100*& DOS 01
000200*01  WRITING-AGENT-CHANGE-RECORD.
000300*================================================================*
000400*                  COPYBOOK MODIFICATIONS                        *
000500*================================================================*
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000700* -------- ----- ----  ------------------------------------------*
000800* SPR667 CT07962 6/04  PUT COMP-3 FIELDS UNDER GROUP ITEMS FOR   * REL2.4
000900*                      MID-TIER FUNCTIONALITY                    * REL2.4
000910*SPR1167 Z000227 2/05  ADDED COUNTERS TO HELP ENSURE THAT WHEN   * SPR1167
000920*                      DATA IN AN OCCURRENCE ARRAY (AS IN THIS   * SPR1167
000930*                      CASE WHERE CPW CAN CONTAIN UP TO 10 OCCS  * SPR1167
000940*                      OF WRITING AGENT) IS CHANGED SO THE       * SPR1167
000950*                      TOTAL NUMBER OF FILLED OCCS IN THE        * SPR1167
000960*                      POST-CHANGE INFO IS DIFFERENT THAN        * SPR1167
000970*                      BEFORE, THE CHANGE WILL BE PROPERLY       * SPR1167
000980*                      APPLIED.                                  * SPR1167
000990* PP0810 Z001923 02/08 MODIFIED TO INCLUDE THE ACTION-IND TO BE  * PP0810
000991*                      USED AT THE FRONT END                     * PP0810
      * 56864  VENKAT 11/07  ADD COVERAGE QUALIFIER                    *   56864
001000*================================================================*
001200     05  COMMON-DATA-AREA.
001300         10  RDW-LENGTH                        PIC S9(04) COMP.
001400         10  FILLER                            PIC  X(02).
001500         10  TRX-COMMON-AREA-KEY.
001600             15  COMPANY-CODE                  PIC  X(03).
001700             15  POLICY-NUMBER                 PIC  X(15).
001800             15  AGENT-ID                      PIC  X(10).
001900             15  AGENT-PROFILE                 PIC  X(03).
002000             15  TRX-CODE                      PIC  X(04).
002100                 88  WRITING-AGENT-CHG-TRX           VALUE 'CPW '.
002200             15  EFFECTIVE-DATE.
002300                 20  EFFECTIVE-YYYY            PIC  9(04).
002400                 20  EFFECTIVE-MM              PIC  9(02).
002500                 20  EFFECTIVE-DD              PIC  9(02).
002600             15  EFFECTIVE-DATE-R REDEFINES
002700                 EFFECTIVE-DATE                PIC 9(08).
002800             15  ONLINE-DATE-TIME-STAMP.
002900                 20  DATE-PROCESSED            PIC  9(07) COMP-3.
003000                 20  TIME-PROCESSED            PIC  9(07) COMP-3.
003100             15  GROUP-PROCESS-INDICATOR       PIC  X(01).
003110                 88  CLIENT-LEVEL              VALUE 'C' 'G'.
003111                 88  GROUP-PLAN-LEVEL          VALUE 'G'.
003120                 88  POLICY-LEVEL              VALUE 'P'.
003130             15  FILLER                        PIC  X(10).
003200         10  HEADER-INFO.
003300             15  ORIGINATOR-INFO.
003400                 20  OPER-ID                   PIC  X(04).
003500                 20  TERM-ID                   PIC  X(04).
003600                 20  ORIGINATOR-CODE           PIC  X(08).
003700             15  ONLINE-DELETED-REVISED-IND    PIC  X(01).
003800                 88  DELETED-TRANSACTION       VALUE 'D'.
003900                 88  REVISED-TRANSACTION       VALUE 'R'.
004000             15  SORT-CLASS-CODE               PIC  9(01).
004100             15  SORT-SEQUENCE                 PIC  9(03).
004200             15  SORT-DATE.
004300                 20  SORT-YYYY                 PIC  9(04).
004400                 20  SORT-MM                   PIC  9(02).
004500                 20  SORT-DD                   PIC  9(02).
004600             15  FILE-CODE-X.
004610                 20  FILE-CODE                 PIC S9(5) COMP-3.
004700             15  PROCESS-DATE.
004800                 20  PROCESS-YYYY              PIC  9(04).
004900                 20  PROCESS-MM                PIC  9(02).
005000                 20  PROCESS-DD                PIC  9(02).
005100             15  SYSTEM-SOURCE-CODE            PIC  X(02).
005200                 88  ONLINE-TRX                VALUE 'OL'.
005300                 88  NEW-BUSINESS              VALUE 'NB'.
005400                 88  VANTAGE-ONE               VALUE 'V1'.
005500                 88  UNIVERSAL-LIFE            VALUE 'UL'.
005600             15  REVERSAL-CODE                 PIC X(01).
005700                 88  REVERSAL-TRX              VALUE 'R'.
005800                 88  REVERSED-TRX              VALUE 'S'.
005900             15  REVERSAL-DATE.
006000                 20  REVERSAL-YYYY             PIC  9(04).
006100                 20  REVERSAL-MM               PIC  9(02).
006200                 20  REVERSAL-DD               PIC  9(02).
006300             15  REVERSAL-FILE-CODE-X.
006310                 20  REVERSAL-FILE-CODE        PIC S9(5) COMP-3.
006400             15  SOURCE-OF-TRX-CODE            PIC  X.
006500                 88  INTERNAL-REVERSAL         VALUE '1'.
006600                 88  EXTERNAL-TRX              VALUE '2'.
006700                 88  INTERNAL-TRX              VALUE '3'.
006800                 88  REAPPLY-TRX               VALUE '4'.
006900             15  TRX-AMOUNT-X.
006910                 20  TRX-AMOUNT               PIC S9(9)V99 COMP-3.
007000             15  ADMIN-SEQUENCE-NO-X.
007010                 20  ADMIN-SEQUENCE-NO         PIC S9(11) COMP-3.
007100             15  COVERAGE-SEQUENCE-NO          PIC XX.
007200             15  EXPLODE-INDICATOR             PIC X.
007300             15  PRODUCT-CODE                  PIC XX.
007400                 88  ANNUITY-PRODUCT        VALUE 'A1' 'A2' 'A3'
007500                                                  'A4'.
007600                 88  ISWL-PRODUCT           VALUE 'I1' 'I2'.
007700                 88  TRAD-PRODUCT           VALUE 'T1' 'T2'.
007800                 88  UL-PRODUCT             VALUE 'U1' 'U2'.
007900                 88  COMMISSION-PRODUCT     VALUE 'C1'.
008000             15  FILLER                        PIC X(5).
008010             15  CLIENT-CONTROL-NUMBER.
008020                 20 SYSTEM-DATE.
008030                    25  SYSTEM-YEAR            PIC 9(2).
008040                    25  SYSTEM-MONTH           PIC 9(2).
008050                    25  SYSTEM-DAY             PIC 9(2).
008060                 20 HOUR-AND-MINUTE            PIC 9(4).
008070                 20 INTERN-EXTERN-IND          PIC X.
008080                    88  EXTERNAL-EXPL-TRX      VALUE 'E'.
008090                    88  INTERNAL-EXPL-TRX      VALUE 'I'.
008091                 20 BATCH-CODE                 PIC XX.
008092                    88  BASE-SYSTEM-BATCH    VALUE '01' THRU '99'.
008093                 20  SEQUENCE-NO                PIC 9(5).
008094             15  CLIENT-ID-NUMBER               PIC X(15).
008095             15  ADMN-POST-NUMBER              PIC X(12).
008096*            15  FILLER                        PIC X(55).          PP0810
008097             15  PPLUS-TRX-COMMON-FETCH-DATA.                      PP0810
008098                 20 ORIG-EFFECTIVE-DATE         PIC 9(08).         PP0810
008099                 20 RECORD-TYPE                 PIC X(01).         PP0810
008100                 20 ACTION-IND                  PIC X(01).         PP0810
008101                 20 HISTORY-PROCESS-DATE        PIC 9(08).         PP0810
008102                 20 PPLUS-FUTURE-USE            PIC X(37).         PP0810
008110             15  ERROR-AREA.
008200                 20  ERROR-CODE                PIC  X(04)
008300                                               OCCURS 10 TIMES.
008310
008311
008312         10  FUND-NUMBER                       PIC X(03).
008313         10  FILLER                            PIC X(38).
008314
008315
008320     05  BROKER-DEALER-INFO.
008330         10  TRADE-PARTNER-ID-NUM              PIC X(20).
008340         10  CLEARINGHOUSE-NAME                PIC X(30).
008350         10  TRADE-PARTNER-CTL-NUM             PIC X(30).
008360         10  CLEARINGHOUSE-CTL-NUM             PIC X(30).
008370         10  DISTRIB-CUST-ACCT-NUM             PIC X(30).
008380         10  DISTRIB-TRX-ID-NUM                PIC X(30).
008390         10  APPLICATION-CTL-NUM               PIC X(20).
008391         10  FILLER-FUTURE-USE                 PIC X(68).
008400     05  TRANSACTION-INFORMATION.
008500         10  PRODUCER-GROUP-CODE             PIC X(02).
008501             88  PRODUCER-GROUP-01           VALUE '01'.
008510         10  SPECIAL-CASE-INDICATOR          PIC X(01).
008520             88  SPECIAL-CASE                VALUE 'Y'.
008600         10  OLD-PRODUCER-INFO.
008800             15  OLD-PRODUCER-CTR  OCCURS 10 TIMES.
008810                 20  OLD-AGENT-ROLE-CODE     PIC X(02).
008900                 20  OLD-AGENT-NUMBER.
009000                     25  OLD-AGENT-ID        PIC X(10).
009010                         88 NO-OLD-AGENT-NUMBER   VALUE SPACES.
009100                     25  OLD-AGENT-PROFILE   PIC X(03).
009200                 20  OLD-AGENT-1ST-COMM-X.
009210                     25  OLD-AGENT-1ST-COMM  PIC S9(3)V99 COMP-3.
009300                     25  OLD-AGENT-1ST-COMM-R  REDEFINES
009400                         OLD-AGENT-1ST-COMM
009500                                       PIC S9(1)V9(04) COMP-3.
009600                 20  OLD-AGENT-1ST-PROD-X.
009610                     25  OLD-AGENT-1ST-PROD  PIC S9(3)V99 COMP-3.
009700                     25  OLD-AGENT-1ST-PROD-R  REDEFINES
009800                         OLD-AGENT-1ST-PROD
009900                                       PIC S9(1)V9(04) COMP-3.
010000                 20  OLD-AGENT-RNL-COMM-X.
010010                     25  OLD-AGENT-RNL-COMM  PIC S9(3)V99 COMP-3.
010100                     25  OLD-AGENT-RNL-COMM-R  REDEFINES
010200                         OLD-AGENT-RNL-COMM
010300                                       PIC S9(1)V9(04) COMP-3.
010400                 20  OLD-AGENT-RNL-PROD-X.
010410                     25  OLD-AGENT-RNL-PROD  PIC S9(3)V99 COMP-3.
010500                     25  OLD-AGENT-RNL-PROD-R  REDEFINES
010600                         OLD-AGENT-RNL-PROD
010700                                       PIC S9(1)V9(04) COMP-3.
010800                 20  RECOUPMENT-IND           PIC X.
010900         10  NEW-PRODUCER-INFO.
011000             15  NEW-PRODUCER-CTR  OCCURS 10 TIMES.
011010                 20  NEW-AGENT-ROLE-CODE     PIC X(02).
011100                 20  NEW-AGENT-NUMBER.
011200                    25  NEW-AGENT-ID        PIC X(10).
011210                         88 NO-NEW-AGENT-NUMBER   VALUE SPACES.
011300                    25  NEW-AGENT-PROFILE   PIC X(03).
011400                 20  NEW-AGENT-1ST-COMM-X.
011410                     25  NEW-AGENT-1ST-COMM  PIC S9(3)V99 COMP-3.
011500                     25  NEW-AGENT-1ST-COMM-R  REDEFINES
011600                         NEW-AGENT-1ST-COMM
011700                                       PIC S9(1)V9(04) COMP-3.
011800                 20  NEW-AGENT-1ST-PROD-X.
011810                     25  NEW-AGENT-1ST-PROD  PIC S9(3)V99 COMP-3.
011900                     25  NEW-AGENT-1ST-PROD-R  REDEFINES
012000                         NEW-AGENT-1ST-PROD
012100                                       PIC S9(1)V9(04) COMP-3.
012200                 20  NEW-AGENT-RNL-COMM-X.
012210                     25  NEW-AGENT-RNL-COMM  PIC S9(3)V99 COMP-3.
012300                     25  NEW-AGENT-RNL-COMM-R  REDEFINES
012400                         NEW-AGENT-RNL-COMM
012500                                       PIC S9(1)V9(04) COMP-3.
012600                 20  NEW-AGENT-RNL-PROD-X.
012610                     25  NEW-AGENT-RNL-PROD  PIC S9(3)V99 COMP-3.
012700                     25  NEW-AGENT-RNL-PROD-R  REDEFINES
012800                         NEW-AGENT-RNL-PROD
012900                                       PIC S9(1)V9(04) COMP-3.
013000                 20  HIERARCHY-INDICATOR
013100                                             PIC X(01).
013110         10  ORIG-COMMISSION-END-DATE        PIC X(08).
013120         10  ORIG-SPECIAL-CASE-INDICATOR     PIC X.
013130         10  ORG-LAST-NON-FIN-ACTIVITY-DATE  PIC X(08).
013140         10  ORIG-ABC-EFFECTIVE-DATE         PIC X(08).
013150             88  ABC-NOT-PAYABLE             VALUE '99999999'.
013200*        10  FILLER                          PIC X(71).            SPR1167
013210         10  PPLUS-OLD-AGENT-CTR             PIC S9(2).            SPR1167
013220         10  PPLUS-NEW-AGENT-CTR             PIC S9(2).            SPR1167
      ******************** I56864  ****** 11/14/2006 ****** START ******   56864
013300*        10  FILLER                          PIC X(67).              56864
               10  COVERAGE-QUALIFIER              PIC X(40).              56864
               10  FILLER                          PIC X(27).              56864
      ******************** I56864  ****** 11/14/2006 ****** END   ******   56864
