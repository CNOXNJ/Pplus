000100*&DOS 01                                                                  
000200*01  HIERARCHY-BUILD-COMM-AREA.                                           
000300*================================================================*        
000400*                  COPYBOOK MODIFICATIONS                        *        
000500*================================================================*        
000600*  ENH #   NAME  YEAR          ENHANCEMENT DESCRIPTION           *        
000700* -------- ----- ----  ------------------------------------------*        
000800* ENH669     2/10/03   CT04962 INHERITANCE/DEFAULTING OF         *        
000900*                              DISTRIBUTOR ATTRIBUTES            *        
001000* MOD2  02/11/2005 CT04961  MODIFIED PRODUCER VERIFICATION       *MOD2    
001010* V-D056 11/28/2005 Z001726 ENHANCED ERROR TRAPPING              *        
      * ENH905 12/01/2008 CT07962 ENHANCED LICENSE AND APPOINTMENT     * ENH905 
      *SPR2490 06/10/2009 CT07692 ENSURE CORRECT DATE IS USED WHEN     * SPR2490
      *                           EDITING FOR INITIAL PAYMENT.  SHOULD * SPR2490
      *                           BE PED, APS, ETC..., NOT EVENT       * SPR2490
      *                           EFFECTIVE DATE.  ALSO, FIX GENERAL   * SPR2490
      *                           DATE VALIDATION ISSUES               * SPR2490
F55964* 55964  CNO4ZK  2022  DSS-F CYCLE CONSOLIDATION                 *        
C55964* 55964  CNO4UM  2023  DSS-C CYCLE CONSOLIDATION                 *        
001100*================================================================*        
001300     05  LINK-INPUT-AREA.                                                 
001400         10  COMPANY-CODE                 PIC X(03).                      
001500         10  POLICY-NUMBER                PIC X(15).                      
001510         10  LEVEL1-AGENT-ROLE-CODE       PIC X(02).                      
001600         10  LEVEL1-AGENT-NUMBER.                                         
001700             15  LEVEL1-AGENT-ID          PIC X(10).                      
001800             15  LEVEL1-AGENT-PROFILE     PIC X(03).                      
001900         10  EFFECTIVE-DATE.                                              
002000             15  EFFECTIVE-YYYY           PIC 9(04).                      
002100             15  EFFECTIVE-MM             PIC 9(02).                      
002200             15  EFFECTIVE-DD             PIC 9(02).                      
002300         10  POLICY-EFFECTIVE-DATE.                                       
002400             15  POLICY-EFF-YYYY          PIC 9(04).                      
002500             15  POLICY-EFF-MM            PIC 9(02).                      
002600             15  POLICY-EFF-DD            PIC 9(02).                      
002700         10  APPLICATION-DATE.                                            
002800             15  APPLICATION-YYYY         PIC 9(04).                      
002900             15  APPLICATION-MM           PIC 9(02).                      
003000             15  APPLICATION-DD           PIC 9(02).                      
003100         10  COVERAGE-PLAN-CODE           PIC X(06).                      
003200         10  STATUTORY-COMPANY-CODE       PIC X(03).                      
003300         10  PRODUCT-CODE                 PIC X(02).                      
003400         10  STATE-CODE                   PIC X(03).                      
003500         10  PRODUCER-GROUP-CODE          PIC XX.                         
003501         10  BYPASS-EDIT-IND              PIC X.                          
003502             88  BYPASS-LEVEL1-EDIT       VALUE '1'.                      
003503             88  BYPASS-ABC-EDIT          VALUE '2'.                      
003504             88  BYPASS-LEVEL1-ABC-EDITS  VALUE '3'.                      
003505         10  RESIDENT-STATE               PIC X(3).                       
003506         10  AGENT-REPLACEMENT-VERIFY     PIC X.                          
003507             88  CPH-AGENT-REPLACEMENT    VALUE 'A'.                      
003508             88  NO-AGENT-REPLACEMENT     VALUE ' '.                      
003510         10  ISSUE-COUNTY                 PIC X(06).                      
003520         10  COMM-OPTION                  PIC X(04).                      
003530*        10  ACMIC-LICENSE-VERIFY-SW      PIC X(1).                ENH905 
003540*        10  FILLER                       PIC X(02).               ENH905 
003550*        10  FILLER                       PIC X(03).              MOD2    
003600         10  HIERARCHY-OVERRIDE-SW        PIC X.                          
003700             88  HIERARCHY-IS-OVERRIDDEN     VALUE 'Y'.                   
F55964             88  HIERARCHY-IS-CONVERSION     VALUE 'C'.                   
               10  COVERAGE-AND-SEQUENCE-ADDED-SW                        ENH905 
                                                PIC X.                   ENH905 
                   88  COVERAGE-AND-SEQUENCE-ADDED                       ENH905 
                                                   VALUE 'Y'.            ENH905 
               10  TRX-CODE                     PIC X(04).               ENH905 
               10  PREMIUM-INDICATOR            PIC X(01).               ENH905 
                   88  ALLOCATE-TO-POLICY          VALUE 'P'.            ENH905 
                   88  ALLOCATE-TO-COVERAGE        VALUE 'C'.            ENH905 
               10  INITIAL-PREM-IND             PIC X.                   ENH905 
               10  EVENT-ISSUE-STATE            PIC X(03).               ENH905 
               10  PCR-HO-RECVD-DATE.                                    ENH905 
                   15  PCR-HO-RECVD-YYYY        PIC 9(04).               ENH905 
                   15  PCR-HO-RECVD-MM          PIC 9(02).               ENH905 
                   15  PCR-HO-RECVD-DD          PIC 9(02).               ENH905 
               10  PCR-APPLN-STATE              PIC X(03).               ENH905 
               10  PCR-DELIVERY-STATE           PIC X(03).               ENH905 
               10  COV-HO-RECVD-DATE.                                    ENH905 
                   15  COV-HO-RECVD-YYYY        PIC 9(04).               ENH905 
                   15  COV-HO-RECVD-MM          PIC 9(02).               ENH905 
                   15  COV-HO-RECVD-DD          PIC 9(02).               ENH905 
               10  COVERAGE-EFFECTIVE-DATE.                              SPR2490
                   15  COVERAGE-EFF-YYYY        PIC 9(04).               SPR2490
                   15  COVERAGE-EFF-MM          PIC 9(02).               SPR2490
                   15  COVERAGE-EFF-DD          PIC 9(02).               SPR2490
               10  COV-ISSUE-STATE              PIC X(03).               ENH905 
               10  COV-RESIDENT-STATE           PIC X(03).               ENH905 
               10  COV-APPLN-STATE              PIC X(03).               ENH905 
               10  COV-DELIVERY-STATE           PIC X(03).               ENH905 
               10  COV-ISSUE-COUNTY             PIC X(06).               ENH905 
F55964         10  THIRD-PARTY-AGENT-DATA.                                      
F55964             15  THIRD-PARTY-AGENT        PIC X(10).                      
F55964             15  THIRD-PARTY-PROFILE      PIC X(03).                      
003800     05  LINK-OUTPUT-AREA.                                                
003810         10  DB2-DATABASE-ERROR-SW        PIC X.                   V-D056 
003820             88  DB2-DATABASE-ERROR       VALUE 'Y'.               V-D056 
003830         10  DB2-DATABASE-TABLE-NAME      PIC X(21).               V-D056 
003900         10  NUMBER-OF-AGENTS             PIC S9(4) COMP.                 
004000         10  ABC-INDICATOR                PIC X.                          
004100             88  ABC-QUALIFIED            VALUE 'Y'.                      
004200         10  ABC-EFFECTIVE-DATE.                                          
004300             15  ABC-EFFECTIVE-YYYY       PIC 9(04).                      
004400             15  ABC-EFFECTIVE-MM         PIC 9(02).                      
004500             15  ABC-EFFECTIVE-DD         PIC 9(02).                      
004510         10  ABC-VALUATION-METHOD         PIC X(01).                      
004520         10  LAST-ABC-VALUATION-DATE.                                     
004530             15  LAST-ABC-VALUATION-YYYY  PIC 9(04).                      
004540             15  LAST-ABC-VALUATION-MM    PIC 9(02).                      
004550             15  LAST-ABC-VALUATION-DD    PIC 9(02).                      
004560         10  NEXT-ABC-VALUATION-DATE.                                     
004570             15  NEXT-ABC-VALUATION-YYYY  PIC 9(04).                      
004580             15  NEXT-ABC-VALUATION-MM    PIC 9(02).                      
004590             15  NEXT-ABC-VALUATION-DD    PIC 9(02).                      
004600         10  FILLER                       PIC X(03).                      
004700         10  AGENT-HIERARCHY OCCURS 20 TIMES.                             
004800             15  AGENT-NUMBER.                                            
004900                 20  AGENT-ID             PIC X(10).                      
005000                 20  AGENT-PROFILE        PIC X(03).                      
005100             15  HIERARCHY-LEVEL          PIC X(02).                      
005200             15  CONTRACT-TYPE-CODE       PIC X(06).                      
005300             15  LICENSE-STATUS           PIC X.                          
005400                 88  PENDING-STATUS       VALUE 'P'.                      
005500             15  COMMISSION-RATE-OVERRIDE PIC S9(3)V9(6) COMP-3.          
005510             15  TABLE-ENTRY-OVERRIDE     PIC X(3).                       
005600             15  OVERRIDE-INDICATOR       PIC X.                          
005610                 88  NO-OVERRIDE          VALUE ' '.                      
005620                 88  RATE-OVERRIDDEN      VALUE 'R'.                      
005630                 88  TABLE-OVERRIDDEN     VALUE 'T'.                      
005700             15  WACC-INDICATOR           PIC X.                          
005710             15  BROKER-DEALER-NUM        PIC X(05).              ENH669  
005720             15  POSITION-TYPE-IND        PIC X(02).              ENH669  
005730                 88  COURTESY-CALC-ONLY  VALUE '01'.              ENH669  
005740                 88  BROKER-DEALER       VALUE '04'.              ENH669  
005750             15  POSITION-TYPE-IND-NUM REDEFINES                  ENH669  
005760                 POSITION-TYPE-IND        PIC 9(02).              ENH669  
                   15  VALIDATION-INDICATOR-CVG PIC X.                   ENH905 
                       88  PRODUCER-PASSED-VALIDATION VALUE 'Y'.         ENH905 
                       88  PRODUCER-IS-EXEMPT   VALUE 'E'.               ENH905 
                       88  PRODUCER-FAILED-EA   VALUE 'N'.               ENH905 
                       88  PRODUCER-FAILED-GS   VALUE 'C'.               ENH905 
                       88  PRODUCER-FAILED-NA   VALUE 'P'.               ENH905 
                   15  VALIDATION-INDICATOR-SEQ PIC X.                   ENH905 
                       88  PRODUCER-PASSED-VALIDATION VALUE 'Y'.         ENH905 
                       88  PRODUCER-IS-EXEMPT   VALUE 'E'.               ENH905 
                       88  PRODUCER-FAILED-EA   VALUE 'N'.               ENH905 
                       88  PRODUCER-FAILED-GS   VALUE 'C'.               ENH905 
                       88  PRODUCER-FAILED-NA   VALUE 'P'.               ENH905 
159771*            15  FILLER                   PIC X(16).               ENH905 
159771             15  LICENSE-ERROR-CODE       PIC X(04).               ENH905 
C55964             15  CAF-OTO-CODE             PIC X(06).                      
C55964             15  FILLER                   PIC X(06).               ENH905 
005770*            15  FILLER                   PIC X(18).               ENH905 
005780*            15  FILLER                   PIC X(25).              ENH669  
005800*        10  RETURN-STATUS                PIC X(04).               ENH905 
005900*            88  SUCCESSFUL-CALL          VALUE SPACES.            ENH905 
               10  RETURN-STATUS.                                        ENH905 
                   15  ERROR-BYTE1              PIC X(01).               ENH905 
                       88 WARNING-LEVEL         VALUE 'W'.               MOD002 
                       88  SUCCESSFUL-CALL      VALUE SPACES.            ENH905 
                       88  WARNING-ERROR        VALUE 'W'.               ENH905 
                       88 SUCCESS-OR-WARN       VALUE 'W' ' '.           MOD002 
                   15  ERROR-BYTE3              PIC X(03).               ENH905 
