000100*01 TCPIP-COMMUNICATION-STREAM.
000200*================================================================*
000300*               E + S   M O D I F I C A T I O N S                *
000400*=================================================================
000500*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *
000600* -------- ----- ----  -------------------------------------------
000700* PP0810   7962  02/2008  PPLUS ARC RETROFIT                     *
      * T0109   CT0DJ20 01/2009  STANDARDIZATION IMPROVEMENTS          *
000700* SRVM   Z000227 02/2009  ADD COMMIT STRATEGY FLAG               *
001100*=================================================================
001110  03  EZASOCKET-HEADER.
001120      05  CICS-TRX                          PIC X(04).
001130      05  DELIM1                            PIC X(1).
001140      05  CLIENT-IN-DATA                    PIC X(35).
001150      05  DELIM2                            PIC X(1).
001160      05  IC-TD-STARTUP                     PIC X(2).
001170          88 INTERVAL-CONTROL                   VALUE 'IC'.
001180          88 TRANSIENT-DATA                     VALUE 'TD'.
001190      05  DELIM3                            PIC X(1).
001191      05  TRX-DELAY                         PIC 9(6).
001200  03  EVENT-AREA.
001300      05  EVENT-REQUEST.
001400          10  REQUEST-TIMESTAMP             PIC X(26).
001500          10  EVENT-INFO.
001600              15  SYSTEM-ID                 PIC X(05).
                        88  PERFORMANCE-PLUS-SYSTEM-ID VALUE 'PP   '.
                        88  VANTAGE-SYSTEM-ID          VALUE 'V1   '.
                        88  WMA-SYSTEM-ID              VALUE 'WMA  '.
001700              15  EVENT-ID-FULL.                                  PP810
001710                  20  EVENT-ID              PIC X(05).            PP810
001720                  20  EVENT-MODE            PIC X(01).            PP810
001730                      88 EVENT-MODE-INQUIRY     VALUE 'I'.        PP810
001740                      88 EVENT-MODE-ADD         VALUE 'A'.        PP810
001750                      88 EVENT-MODE-UPDATE      VALUE 'U'.        PP810
001760                      88 EVENT-MODE-DELETE      VALUE 'D'.        PP810
001800              15  USER-ID                   PIC X(20).
001900              15  USER-PWD                  PIC X(20).
002000              15  USER-IP                   PIC X(15).
002100              15  TRX-CODE                  PIC X(04).
002200              15  PROD-CODE                 PIC X(02).
002300              15  TASK-NUMBER               PIC X(04).
002400              15  TASK-INVOCATION           PIC X(01).
002500                  88  WEBSERVER-INVOCATION      VALUE 'J'.
002600                  88  WEBSERVICES-INVOCATION    VALUE 'W'.
002700                  88  DIRECT-PARM-CALL          VALUE 'D'.
002800                  88  UNKNOWN-INVOCATION        VALUE 'U'.
002900                  88  VALID-INVOCATION          VALUE 'J' 'W'
003000                                                      'D' 'U'.
003100          10  MROCONTROLFIELDS.
003200              20  MROCONTROLINDICATOR       PIC X.
003300                  88  MROTASK                   VALUE 'Y'.
003400                  88  NONMROTASK                VALUE 'N' ' '.
003500              20  MROCONTROLAORREGION       PIC X(04).
003600              20  MROTSQUEUENAME            PIC X(08).
003700              20  MROCONTROLUSERDATA        PIC X(10).
003800          10  MESSAGEKEY                    PIC X(20).
003900              88  DIRECTPARAMETERREQUEST        VALUE ALL '*'.
004000          10  INPUTOPERATIONCODE            PIC X(01).
004100              88  ACTIONREQUESTED               VALUE 'A'.
004200              88  VALIDXMLINPUTOPERATIONCODE    VALUE 'A'.
004300          10  HIGHESTINPUTRECORDSEQ         PIC 9(04).
004400          10  ERROROVERRIDEIND              PIC X(01).
004500              88  OVERRIDEERRORS                VALUE  'Y'.
004600              88  VALIDXMLERROROVERRIDE         VALUES 'Y' 'N'.
004700          10  RTDCIND                       PIC X(01).
004800              88  PROCESSREALTIME               VALUE 'R'.
004900              88  PROCESSDATACOLLECT            VALUE 'D'.
005000              88  PENDTOREVOLVEERR              VALUE 'P'.
005100              88  VALIDXMLRTDCIND               VALUE 'D' 'R'
005200                                                      'P'.
005300          10  RETURNOVERRIDDENERRORSIND     PIC X(01).
005400              88  DONTRETURNOVERRIDDENRERRORS   VALUES 'N'.
005500              88  RETURNOVERRIDDENRERRORS       VALUES 'R' 'Y'.
005600              88  RETURNOVERRIDDENWERRORS       VALUES 'W' 'Y'.
005700              88  VALIDXMLRETORERRORSIND        VALUES 'R' 'W'
005800                                                       'Y' 'N'.
005900          10  RESTRICTCODEREMOVALIND        PIC X.
006000          10  SUSPENDCODEREMOVALIND         PIC X.
006100          10  DCRCREVISE.
006200              15  DCRCREVISEIND             PIC X.
006300              15  DCRCREVISEDKEY            PIC X(56).
006400          10  DATASOURCES.
006500              15 FILECONTROL                PIC X(06).
006600              15 BUISNESSRULES.
006700                 20 BR-DATABASE             PIC X(08).
006800                 20 BR-SCHEMA               PIC X(08).
006900              15 APPLICATION.
007000                 20 AP-DATABASE             PIC X(08).
007100                 20 AP-SCHEMA               PIC X(08).
                10  COMMIT-STRATEGY               PIC X.                SRVM
                    88  COMMIT-EVENT-ATOMICALLY       VALUE 'A'.        SRVM   
                    88  COMMIT-EACH-TRX-INDIVIDUALLY  VALUE 'I'.        SRVM
007110          10  FILLER                        PIC X(50).            SRVM
007200      05  EVENT-RESPONSE.
007300          10  RESPONSE-TIMESTAMP            PIC X(26).
007400          10  RETURNDATAAREALENGTH          PIC 9(09).
007500          10  OUTPUTOPERATIONCODE           PIC X(01).
007600              88  RESPONSEDELIVERED             VALUE 'R'.
007700          10  HIGHESTOUTPUTRECORDSEQ        PIC 9(04).
007800          10  RETURNSTATUS                  PIC X(04).
007900              88  FAILEDTOPROCESSEVENT          VALUE 'FAIL'.
008000              88  EVENTPROCESSEDNOERRORS        VALUE 'SUCC'.
008100              88  EVENTPROCESSEDHASERRORS       VALUE 'ERRS'.
008200              88  EVENTPROCESSEDHASMESSAGES     VALUE 'MSGS'.
008300          10  ERRORCODE                     PIC X(04).
008400              88  EVENT-SUCCESSFUL              VALUE SPACES.
008500              88  INVALIDXMLSYSTEMID            VALUE 'XGM1'.
008600              88  INVALIDXEVENTID               VALUE 'XGM2'.
008700              88  INVALIDXMLMESSAGEKEY          VALUE 'XGM3'.
008800              88  INVALIDXMLINPUTOPCODE         VALUE 'XGM4'.
008900              88  INVALIDXMLHIGHESTINPRECSEQ    VALUE 'XGM5'.
009000              88  INVALIDXMLERROROVERRIDEIND    VALUE 'XGM6'.
009100              88  INVALIDXMLRTDCIND             VALUE 'XGM7'.
009200              88  INVALIDXMLRETORERRORSIND      VALUE 'XGM8'.
009300              88  EXCEEDMAXREQFORDIRECTCALL     VALUE 'XGM9'.
009400              88  ROWNOTFOUNDERROR              VALUE 'XGNF'.
009500              88  COMMDBACCESSERROR             VALUE 'XGDA'.
009600              88  ROWINSERTERROR                VALUE 'XGIS'.
009700              88  EVENTALREADYPROCESSED         VALUE 'XGAP'.
009800              88  SYSTEM-ID-UNSUPPORTED         VALUE 'XGUS'.
009900              88  TWAMISSINGORINVALIDLENGTH     VALUE 'XGTW'.
010000              88  MAXINPUTREQUESTSEXCEEDED      VALUE 'XGMX'.
010100          10  FILLER                        PIC X(100).           PP810
